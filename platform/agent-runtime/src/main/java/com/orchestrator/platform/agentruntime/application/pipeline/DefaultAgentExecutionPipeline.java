package com.orchestrator.platform.agentruntime.application.pipeline;

import com.orchestrator.platform.agentruntime.domain.lifecycle.AgentLifecycleManager;
import com.orchestrator.platform.agentruntime.domain.lifecycle.AgentStateMachine;
import com.orchestrator.platform.agentruntime.domain.model.AgentContext;
import com.orchestrator.platform.agentruntime.domain.model.AgentDefinition;
import com.orchestrator.platform.agentruntime.domain.model.AgentExecutionResult;
import com.orchestrator.platform.agentruntime.domain.model.AgentInput;
import com.orchestrator.platform.agentruntime.domain.model.AgentOutput;
import com.orchestrator.platform.agentruntime.domain.model.AgentState;
import com.orchestrator.platform.agentruntime.domain.model.AgentStatistics;
import com.orchestrator.platform.agentruntime.memory.MemoryResult;
import com.orchestrator.platform.agentruntime.modelrouting.ModelConfiguration;
import com.orchestrator.platform.agentruntime.modelrouting.ModelRequest;
import com.orchestrator.platform.agentruntime.modelrouting.ModelResponse;

import java.time.Duration;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

public final class DefaultAgentExecutionPipeline implements AgentExecutionPipeline {

    private final PolicyEvaluationStage policyEvaluationStage;
    private final ContextEnrichmentStage contextEnrichmentStage;
    private final MemoryRetrievalStage memoryRetrievalStage;
    private final PromptResolutionStage promptResolutionStage;
    private final ToolPlanningStage toolPlanningStage;
    private final ModelSelectionStage modelSelectionStage;
    private final LlmExecutionStage llmExecutionStage;
    private final OutputValidationStage outputValidationStage;
    private final MemoryUpdateStage memoryUpdateStage;

    public DefaultAgentExecutionPipeline(PolicyEvaluationStage policyEvaluationStage,
                                         ContextEnrichmentStage contextEnrichmentStage,
                                         MemoryRetrievalStage memoryRetrievalStage,
                                         PromptResolutionStage promptResolutionStage,
                                         ToolPlanningStage toolPlanningStage,
                                         ModelSelectionStage modelSelectionStage,
                                         LlmExecutionStage llmExecutionStage,
                                         OutputValidationStage outputValidationStage,
                                         MemoryUpdateStage memoryUpdateStage) {
        this.policyEvaluationStage = policyEvaluationStage;
        this.contextEnrichmentStage = contextEnrichmentStage;
        this.memoryRetrievalStage = memoryRetrievalStage;
        this.promptResolutionStage = promptResolutionStage;
        this.toolPlanningStage = toolPlanningStage;
        this.modelSelectionStage = modelSelectionStage;
        this.llmExecutionStage = llmExecutionStage;
        this.outputValidationStage = outputValidationStage;
        this.memoryUpdateStage = memoryUpdateStage;
    }

    @Override
    public AgentExecutionResult execute(AgentDefinition definition, AgentContext context, AgentInput input) {
        Instant started = Instant.now();
        AgentLifecycleManager lifecycleManager = new AgentLifecycleManager(new AgentStateMachine());
        try {
            lifecycleManager.moveTo(AgentState.INITIALIZED);
            lifecycleManager.moveTo(AgentState.READY);
            lifecycleManager.moveTo(AgentState.RUNNING);

            policyEvaluationStage.evaluate(definition, input);
            AgentContext enrichedContext = contextEnrichmentStage.enrich(context);

            lifecycleManager.moveTo(AgentState.MEMORY_LOOKUP);
            MemoryResult memoryResult = memoryRetrievalStage.retrieve(enrichedContext);

            lifecycleManager.moveTo(AgentState.RUNNING);
            String prompt = promptResolutionStage.resolve(definition, enrichedContext);
            toolPlanningStage.plan(enrichedContext);

            lifecycleManager.moveTo(AgentState.MODEL_INFERENCE);
            Map<String, Object> requestContext = new HashMap<>(input.payload());
            requestContext.put("memoryRecords", memoryResult.records());
            ModelRequest modelRequest = new ModelRequest(
                    prompt,
                    new ModelConfiguration(0.2d, 2048, "standard", "balanced", Map.of()),
                    requestContext,
                    null
            );
            modelSelectionStage.select(modelRequest);
            ModelResponse modelResponse = llmExecutionStage.execute(modelRequest);

            lifecycleManager.moveTo(AgentState.VALIDATION);
            AgentOutput output = new AgentOutput(modelResponse.structuredOutput(), modelResponse.text(), 1.0d);
            outputValidationStage.validate(output);
            memoryUpdateStage.update(enrichedContext, output);

            lifecycleManager.moveTo(AgentState.COMPLETED);
            Duration latency = Duration.between(started, Instant.now());
            AgentStatistics statistics = new AgentStatistics(
                    modelResponse.inputTokens(),
                    modelResponse.outputTokens(),
                    latency,
                    modelResponse.estimatedCost(),
                    0,
                    memoryResult.records().size(),
                    1
            );
            return AgentExecutionResult.success(output, statistics);
        } catch (RuntimeException ex) {
            if (lifecycleManager.currentState() != AgentState.FAILED && lifecycleManager.currentState() != AgentState.CANCELLED) {
                lifecycleManager.moveTo(AgentState.FAILED);
            }
            return AgentExecutionResult.failure(lifecycleManager.currentState(), ex.getMessage(), ex);
        }
    }
}
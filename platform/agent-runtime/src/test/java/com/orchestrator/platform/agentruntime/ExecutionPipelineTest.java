package com.orchestrator.platform.agentruntime;

import com.orchestrator.platform.agentruntime.application.pipeline.DefaultAgentExecutionPipeline;
import com.orchestrator.platform.agentruntime.domain.model.AgentCapabilities;
import com.orchestrator.platform.agentruntime.domain.model.AgentConfiguration;
import com.orchestrator.platform.agentruntime.domain.model.AgentContext;
import com.orchestrator.platform.agentruntime.domain.model.AgentDefinition;
import com.orchestrator.platform.agentruntime.domain.model.AgentExecutionResult;
import com.orchestrator.platform.agentruntime.domain.model.AgentInput;
import com.orchestrator.platform.agentruntime.domain.model.AgentMetadata;
import com.orchestrator.platform.agentruntime.domain.model.AgentPolicySet;
import com.orchestrator.platform.agentruntime.memory.MemoryResult;
import com.orchestrator.platform.agentruntime.modelrouting.ModelConfiguration;
import com.orchestrator.platform.agentruntime.modelrouting.ModelMetadata;
import com.orchestrator.platform.agentruntime.modelrouting.ModelResponse;
import com.orchestrator.platform.agentruntime.modelrouting.ModelSelection;
import com.orchestrator.platform.agentruntime.modelrouting.ModelCapabilities;
import com.orchestrator.platform.agentruntime.tool.ToolPlan;
import com.orchestrator.platform.coredomain.valueobject.AgentId;
import com.orchestrator.platform.coredomain.valueobject.AgentReference;
import com.orchestrator.platform.coredomain.valueobject.PromptId;
import com.orchestrator.platform.coredomain.valueobject.PromptReference;
import com.orchestrator.platform.coredomain.valueobject.Version;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ExecutionPipelineTest {

    @Test
    void shouldExecuteAgentPipelineInExpectedOrder() {
        List<String> calls = new ArrayList<>();
        DefaultAgentExecutionPipeline pipeline = new DefaultAgentExecutionPipeline(
                (definition, input) -> {
                    calls.add("policy");
                    return List.of();
                },
                context -> {
                    calls.add("enrich");
                    return context;
                },
                context -> {
                    calls.add("memory-retrieve");
                    return new MemoryResult(List.of(Map.of("m", 1)));
                },
                (definition, context) -> {
                    calls.add("prompt");
                    return "prompt";
                },
                context -> {
                    calls.add("tool-plan");
                    return new ToolPlan(List.of());
                },
                request -> {
                    calls.add("model-select");
                    return new ModelSelection(
                            new ModelMetadata("model-1", "provider", "global", "balanced", Map.of()),
                            new ModelCapabilities(Set.of("text"), Set.of(), false, true)
                    );
                },
                request -> {
                    calls.add("llm");
                    return new ModelResponse("answer", Map.of("answer", "yes"), 10, 20, 0.03d);
                },
                output -> calls.add("output-validate"),
                (context, output) -> calls.add("memory-update")
        );

        AgentExecutionResult result = pipeline.execute(definition(), context(), new AgentInput(Map.of("input", "value"), Map.of()));

        assertEquals("yes", result.output().payload().get("answer"));
        assertEquals(List.of(
                "policy",
                "enrich",
                "memory-retrieve",
                "prompt",
                "tool-plan",
                "model-select",
                "llm",
                "output-validate",
                "memory-update"
        ), calls);
    }

    private static AgentDefinition definition() {
        return new AgentDefinition(
                new AgentReference(new AgentId("agent-1"), new Version(1, 0, 0)),
                new PromptReference(new PromptId("prompt-1"), new Version(1, 0, 0)),
                new AgentMetadata("agent-1", "Agent 1", "team", "low", Set.of("ops"), Map.of()),
                new AgentConfiguration(Duration.ofSeconds(5), 2, "default", Map.of()),
                new AgentCapabilities(Set.of(), Set.of(), Set.of("json"), false),
                new AgentPolicySet(Set.of(), Set.of()),
                Map.of()
        );
    }

    private static AgentContext context() {
        return new AgentContext("e-1", "w-1", "1.0.0", "tenant", "user", "trace", "corr", Map.of(), Instant.now());
    }
}
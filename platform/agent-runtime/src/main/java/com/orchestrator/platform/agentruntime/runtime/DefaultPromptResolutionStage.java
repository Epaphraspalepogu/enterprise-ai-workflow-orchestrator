package com.orchestrator.platform.agentruntime.runtime;

import com.orchestrator.platform.agentruntime.application.pipeline.PromptResolutionStage;
import com.orchestrator.platform.agentruntime.domain.model.AgentContext;
import com.orchestrator.platform.agentruntime.domain.model.AgentDefinition;
import com.orchestrator.platform.agentruntime.prompt.PromptOptimizer;
import com.orchestrator.platform.agentruntime.prompt.PromptRenderer;
import com.orchestrator.platform.agentruntime.prompt.PromptResolver;
import com.orchestrator.platform.agentruntime.prompt.PromptTemplate;
import com.orchestrator.platform.agentruntime.prompt.PromptValidator;
import com.orchestrator.platform.agentruntime.prompt.PromptVariables;
import com.orchestrator.platform.agentruntime.prompt.PromptVersionResolver;

import java.util.HashMap;

public final class DefaultPromptResolutionStage implements PromptResolutionStage {

    private final PromptVersionResolver promptVersionResolver;
    private final PromptResolver promptResolver;
    private final PromptRenderer promptRenderer;
    private final PromptOptimizer promptOptimizer;
    private final PromptValidator promptValidator;

    public DefaultPromptResolutionStage(PromptVersionResolver promptVersionResolver,
                                        PromptResolver promptResolver,
                                        PromptRenderer promptRenderer,
                                        PromptOptimizer promptOptimizer,
                                        PromptValidator promptValidator) {
        this.promptVersionResolver = promptVersionResolver;
        this.promptResolver = promptResolver;
        this.promptRenderer = promptRenderer;
        this.promptOptimizer = promptOptimizer;
        this.promptValidator = promptValidator;
    }

    @Override
    public String resolve(AgentDefinition definition, AgentContext context) {
        PromptTemplate template = promptResolver.resolve(promptVersionResolver.resolveRuntimeReference(definition.promptReference()));
        HashMap<String, Object> variables = new HashMap<>(context.workflowVariables());
        variables.put("tenantId", context.tenantId());
        String rendered = promptRenderer.render(template, new PromptVariables(variables));
        String optimized = promptOptimizer.optimize(rendered);
        promptValidator.validate(optimized);
        return optimized;
    }
}
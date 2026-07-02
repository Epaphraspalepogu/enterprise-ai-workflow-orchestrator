package com.orchestrator.platform.promptruntime.execution;

import com.orchestrator.platform.coredomain.valueobject.NodeType;
import com.orchestrator.platform.coredomain.workflow.WorkflowNode;
import com.orchestrator.platform.coredomain.workflow.WorkflowNodeConfiguration;
import com.orchestrator.platform.executionengine.context.ExecutionContext;
import com.orchestrator.platform.executionengine.interpreter.NodeExecutionResult;
import com.orchestrator.platform.executionengine.interpreter.NodeExecutor;
import com.orchestrator.platform.promptruntime.domain.model.PromptDefinition;
import com.orchestrator.platform.promptruntime.runtime.PromptRuntime;
import com.orchestrator.platform.promptruntime.registry.PromptRegistry;

import java.time.Instant;

public final class PromptNodeExecutor implements NodeExecutor {

    private final PromptRuntime promptRuntime;
    private final PromptRegistry promptRegistry;
    private final ExecutionContextMapper contextMapper;
    private final NodeResultMapper resultMapper;
    private final PromptRuntimeEventPublisher eventPublisher;

    public PromptNodeExecutor(PromptRuntime promptRuntime,
                              PromptRegistry promptRegistry,
                              ExecutionContextMapper contextMapper,
                              NodeResultMapper resultMapper,
                              PromptRuntimeEventPublisher eventPublisher) {
        this.promptRuntime = promptRuntime;
        this.promptRegistry = promptRegistry;
        this.contextMapper = contextMapper;
        this.resultMapper = resultMapper;
        this.eventPublisher = eventPublisher;
    }

    @Override
    public boolean supports(WorkflowNode node) {
        return node.type() == NodeType.PROMPT;
    }

    @Override
    public NodeExecutionResult execute(WorkflowNode node, ExecutionContext context) {
        if (!(node.configuration() instanceof WorkflowNodeConfiguration.PromptNodeConfiguration configuration)) {
            throw new IllegalStateException("prompt node configuration expected");
        }
        eventPublisher.publish(new PromptRuntimeEvent(context.metadata().executionId().value(), node.nodeId().value(), "prompt.node.started", Instant.now()));
        PromptDefinition definition = promptRegistry.resolve(configuration.prompt());
        var output = promptRuntime.render(definition, contextMapper.toPromptVariables(context), contextMapper.toPromptContext(context));
        eventPublisher.publish(new PromptRuntimeEvent(context.metadata().executionId().value(), node.nodeId().value(), "prompt.node.completed", Instant.now()));
        return resultMapper.map(output);
    }
}
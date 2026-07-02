package com.orchestrator.platform.knowledgememoryruntime.execution;

import com.orchestrator.platform.coredomain.valueobject.NodeType;
import com.orchestrator.platform.coredomain.workflow.WorkflowNode;
import com.orchestrator.platform.coredomain.workflow.WorkflowNodeConfiguration;
import com.orchestrator.platform.executionengine.context.ExecutionContext;
import com.orchestrator.platform.executionengine.interpreter.NodeExecutionResult;
import com.orchestrator.platform.executionengine.interpreter.NodeExecutor;
import com.orchestrator.platform.knowledgememoryruntime.runtime.KnowledgeMemoryRuntime;

import java.time.Instant;

public final class KnowledgeNodeExecutor implements NodeExecutor {

    private final KnowledgeMemoryRuntime runtime;
    private final ExecutionContextMapper contextMapper;
    private final NodeResultMapper nodeResultMapper;
    private final KnowledgeMemoryEventPublisher eventPublisher;

    public KnowledgeNodeExecutor(KnowledgeMemoryRuntime runtime,
                                 ExecutionContextMapper contextMapper,
                                 NodeResultMapper nodeResultMapper,
                                 KnowledgeMemoryEventPublisher eventPublisher) {
        this.runtime = runtime;
        this.contextMapper = contextMapper;
        this.nodeResultMapper = nodeResultMapper;
        this.eventPublisher = eventPublisher;
    }

    @Override
    public boolean supports(WorkflowNode node) {
        return node.type() == NodeType.KNOWLEDGE;
    }

    @Override
    public NodeExecutionResult execute(WorkflowNode node, ExecutionContext context) {
        if (!(node.configuration() instanceof WorkflowNodeConfiguration.KnowledgeNodeConfiguration configuration)) {
            throw new IllegalStateException("knowledge node configuration expected");
        }
        eventPublisher.publish(new KnowledgeMemoryRuntimeEvent(context.metadata().executionId().value(), node.nodeId().value(), "knowledge.node.started", Instant.now()));
        var runtimeContext = runtime.buildContext(contextMapper.map(context, configuration.sourceReference().sourceId()));
        eventPublisher.publish(new KnowledgeMemoryRuntimeEvent(context.metadata().executionId().value(), node.nodeId().value(), "knowledge.node.completed", Instant.now()));
        return nodeResultMapper.map(runtimeContext);
    }
}
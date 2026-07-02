package com.orchestrator.platform.knowledgememoryruntime.execution;

import com.orchestrator.platform.executionengine.context.ExecutionContext;
import com.orchestrator.platform.executionengine.interpreter.NodeExecutionResult;
import com.orchestrator.platform.executionengine.interpreter.NodeExecutor;
import com.orchestrator.platform.coredomain.workflow.WorkflowNode;
import com.orchestrator.platform.knowledgememoryruntime.runtime.KnowledgeMemoryRuntime;

import java.time.Instant;

public final class RetrievalNodeExecutor implements NodeExecutor {

    private final KnowledgeMemoryRuntime runtime;
    private final ExecutionContextMapper contextMapper;
    private final NodeResultMapper nodeResultMapper;
    private final KnowledgeMemoryEventPublisher eventPublisher;

    public RetrievalNodeExecutor(KnowledgeMemoryRuntime runtime,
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
        return node.label().toLowerCase().contains("retrieval") || node.label().toLowerCase().contains("search");
    }

    @Override
    public NodeExecutionResult execute(WorkflowNode node, ExecutionContext context) {
        eventPublisher.publish(new KnowledgeMemoryRuntimeEvent(context.metadata().executionId().value(), node.nodeId().value(), "retrieval.node.started", Instant.now()));
        var runtimeContext = runtime.buildContext(contextMapper.map(context, node.label()));
        eventPublisher.publish(new KnowledgeMemoryRuntimeEvent(context.metadata().executionId().value(), node.nodeId().value(), "retrieval.node.completed", Instant.now()));
        return nodeResultMapper.map(runtimeContext);
    }
}
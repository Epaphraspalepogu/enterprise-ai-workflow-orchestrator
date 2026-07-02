package com.orchestrator.platform.knowledgememoryruntime.integration.agent;

import com.orchestrator.platform.knowledgememoryruntime.context.ContextRequest;
import com.orchestrator.platform.knowledgememoryruntime.context.RuntimeContext;
import com.orchestrator.platform.knowledgememoryruntime.runtime.KnowledgeMemoryRuntime;

import java.util.Map;

public final class AgentContextBuilderBridge {

    private final KnowledgeMemoryRuntime knowledgeMemoryRuntime;

    public AgentContextBuilderBridge(KnowledgeMemoryRuntime knowledgeMemoryRuntime) {
        this.knowledgeMemoryRuntime = knowledgeMemoryRuntime;
    }

    public RuntimeContext build(String executionId, String tenantId, String userId, String query, Map<String, Object> workflowContext) {
        return knowledgeMemoryRuntime.buildContext(new ContextRequest(executionId, tenantId, userId, query, workflowContext, Map.of(), Map.of()));
    }
}
package com.orchestrator.platform.knowledgememoryruntime.runtime;

import com.orchestrator.platform.knowledgememoryruntime.context.ContextRequest;
import com.orchestrator.platform.knowledgememoryruntime.domain.model.MemoryContext;
import com.orchestrator.platform.knowledgememoryruntime.memory.MemoryKindMapper;
import com.orchestrator.platform.knowledgememoryruntime.memory.MemoryProvider;
import com.orchestrator.platform.knowledgememoryruntime.memory.MemoryRequest;
import com.orchestrator.platform.knowledgememoryruntime.retrieval.MemoryRetrievalStage;

public final class DefaultMemoryRetrievalStage implements MemoryRetrievalStage {

    private final MemoryProvider memoryProvider;

    public DefaultMemoryRetrievalStage(MemoryProvider memoryProvider) {
        this.memoryProvider = memoryProvider;
    }

    @Override
    public MemoryContext retrieve(ContextRequest request) {
        var response = memoryProvider.retrieve(new MemoryRequest(request.executionId(), MemoryKindMapper.defaultKind(), request.query(), request.workflowContext()));
        return new MemoryContext(response.entries(), request.workflowContext(), "memory-context");
    }
}
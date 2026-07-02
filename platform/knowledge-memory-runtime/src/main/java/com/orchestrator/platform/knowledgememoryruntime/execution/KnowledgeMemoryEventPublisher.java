package com.orchestrator.platform.knowledgememoryruntime.execution;

public interface KnowledgeMemoryEventPublisher {
    void publish(KnowledgeMemoryRuntimeEvent event);
}
package com.orchestrator.platform.knowledgememoryruntime.execution;

import java.time.Instant;

public record KnowledgeMemoryRuntimeEvent(String executionId, String nodeId, String eventName, Instant occurredAt) {
}
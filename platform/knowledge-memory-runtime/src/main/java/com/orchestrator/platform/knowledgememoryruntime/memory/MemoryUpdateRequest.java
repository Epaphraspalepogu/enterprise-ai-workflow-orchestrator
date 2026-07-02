package com.orchestrator.platform.knowledgememoryruntime.memory;

import com.orchestrator.platform.knowledgememoryruntime.domain.model.MemoryEntry;
import com.orchestrator.platform.knowledgememoryruntime.domain.model.MemoryKind;

public record MemoryUpdateRequest(String executionId, MemoryKind kind, MemoryEntry entry) {
}
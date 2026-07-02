package com.orchestrator.platform.knowledgememoryruntime.memory;

import com.orchestrator.platform.knowledgememoryruntime.domain.model.MemoryKind;

public final class MemoryKindMapper {

    private MemoryKindMapper() {
    }

    public static MemoryKind defaultKind() {
        return MemoryKind.CONVERSATION;
    }
}
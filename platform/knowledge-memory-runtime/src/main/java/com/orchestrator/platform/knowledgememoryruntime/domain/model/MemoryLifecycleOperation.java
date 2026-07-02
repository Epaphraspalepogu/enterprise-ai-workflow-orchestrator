package com.orchestrator.platform.knowledgememoryruntime.domain.model;

public enum MemoryLifecycleOperation {
    CREATE,
    READ,
    UPDATE,
    DELETE,
    ARCHIVE,
    SNAPSHOT,
    RESTORE,
    COMPRESS,
    EXPIRE
}
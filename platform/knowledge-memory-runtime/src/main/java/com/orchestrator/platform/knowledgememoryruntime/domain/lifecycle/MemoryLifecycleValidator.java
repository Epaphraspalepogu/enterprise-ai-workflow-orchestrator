package com.orchestrator.platform.knowledgememoryruntime.domain.lifecycle;

import com.orchestrator.platform.knowledgememoryruntime.domain.model.MemoryLifecycleOperation;
import com.orchestrator.platform.knowledgememoryruntime.domain.model.MemoryStatus;

import java.util.Map;
import java.util.Set;

public final class MemoryLifecycleValidator {

    private static final Map<MemoryStatus, Set<MemoryLifecycleOperation>> ALLOWED = Map.of(
            MemoryStatus.ACTIVE, Set.of(
                    MemoryLifecycleOperation.CREATE,
                    MemoryLifecycleOperation.READ,
                    MemoryLifecycleOperation.UPDATE,
                    MemoryLifecycleOperation.DELETE,
                    MemoryLifecycleOperation.ARCHIVE,
                    MemoryLifecycleOperation.SNAPSHOT,
                    MemoryLifecycleOperation.COMPRESS,
                    MemoryLifecycleOperation.EXPIRE),
            MemoryStatus.ARCHIVED, Set.of(MemoryLifecycleOperation.READ, MemoryLifecycleOperation.RESTORE, MemoryLifecycleOperation.DELETE),
            MemoryStatus.SNAPSHOTTED, Set.of(MemoryLifecycleOperation.READ, MemoryLifecycleOperation.RESTORE, MemoryLifecycleOperation.DELETE),
            MemoryStatus.COMPRESSED, Set.of(MemoryLifecycleOperation.READ, MemoryLifecycleOperation.UPDATE, MemoryLifecycleOperation.SNAPSHOT, MemoryLifecycleOperation.EXPIRE),
            MemoryStatus.EXPIRED, Set.of(MemoryLifecycleOperation.READ, MemoryLifecycleOperation.DELETE),
            MemoryStatus.DELETED, Set.of()
    );

    public void validate(MemoryStatus status, MemoryLifecycleOperation operation) {
        if (!ALLOWED.getOrDefault(status, Set.of()).contains(operation)) {
            throw new IllegalStateException("invalid memory lifecycle operation: " + operation + " for status " + status);
        }
    }
}
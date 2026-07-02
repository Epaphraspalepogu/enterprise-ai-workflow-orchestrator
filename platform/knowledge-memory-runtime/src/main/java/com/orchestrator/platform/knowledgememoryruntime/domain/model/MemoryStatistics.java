package com.orchestrator.platform.knowledgememoryruntime.domain.model;

public record MemoryStatistics(int entryCount, int snapshotCount, int compressedEntries, long estimatedTokens) {
    public static MemoryStatistics empty() {
        return new MemoryStatistics(0, 0, 0, 0L);
    }
}
package com.orchestrator.platform.knowledgememoryruntime.domain.model;

import java.time.Duration;

public record MemoryPolicy(String name, Duration retentionPeriod, boolean allowCompression, boolean allowRestore) {
}
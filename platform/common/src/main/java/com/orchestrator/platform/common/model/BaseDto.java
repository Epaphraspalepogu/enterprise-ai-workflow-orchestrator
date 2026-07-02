package com.orchestrator.platform.common.model;

import java.time.Instant;

public record BaseDto(
        String id,
        String tenantId,
        Instant createdAt,
        Instant updatedAt,
        Long version
) {
}
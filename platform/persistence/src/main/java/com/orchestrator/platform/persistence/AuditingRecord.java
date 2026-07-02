package com.orchestrator.platform.persistence;

import java.time.Instant;

public interface AuditingRecord {
    Instant createdAt();

    Instant updatedAt();

    String createdBy();

    String updatedBy();
}
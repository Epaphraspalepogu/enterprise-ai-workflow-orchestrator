package com.orchestrator.platform.interfaces;

import java.time.Instant;

public interface Auditable {
    Instant createdAt();

    Instant updatedAt();

    String createdBy();
}
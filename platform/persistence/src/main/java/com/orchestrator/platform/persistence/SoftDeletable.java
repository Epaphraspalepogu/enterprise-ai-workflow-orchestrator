package com.orchestrator.platform.persistence;

import java.time.Instant;

public interface SoftDeletable {
    Instant deletedAt();

    String deletedBy();
}
package com.orchestrator.platform.domain;

import com.orchestrator.platform.common.id.EntityId;

import java.time.Instant;

public abstract class AuditableEntity extends VersionedEntity {

    private final Instant createdAt;
    private final String createdBy;
    private Instant updatedAt;

    protected AuditableEntity(EntityId id, long version, Instant createdAt, String createdBy) {
        super(id, version);
        this.createdAt = createdAt;
        this.createdBy = createdBy;
        this.updatedAt = createdAt;
    }

    public Instant createdAt() {
        return createdAt;
    }

    public String createdBy() {
        return createdBy;
    }

    public Instant updatedAt() {
        return updatedAt;
    }

    public void touch(Instant updatedAt) {
        this.updatedAt = updatedAt;
        incrementVersion();
    }
}
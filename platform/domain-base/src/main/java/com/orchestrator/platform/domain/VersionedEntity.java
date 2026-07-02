package com.orchestrator.platform.domain;

import com.orchestrator.platform.common.id.EntityId;

public abstract class VersionedEntity extends BaseEntity {

    private long version;

    protected VersionedEntity(EntityId id, long version) {
        super(id);
        this.version = version;
    }

    public long version() {
        return version;
    }

    public void incrementVersion() {
        this.version++;
    }
}
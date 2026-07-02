package com.orchestrator.platform.domain;

import com.orchestrator.platform.common.id.EntityId;

import java.util.Objects;

public abstract class BaseEntity {

    private final EntityId id;

    protected BaseEntity(EntityId id) {
        this.id = Objects.requireNonNull(id, "id must not be null");
    }

    public EntityId id() {
        return id;
    }
}
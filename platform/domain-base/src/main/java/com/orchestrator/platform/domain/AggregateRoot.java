package com.orchestrator.platform.domain;

import com.orchestrator.platform.common.id.EntityId;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class AggregateRoot extends AuditableEntity {

    private final List<DomainEvent> domainEvents = new ArrayList<>();

    protected AggregateRoot(EntityId id, long version, java.time.Instant createdAt, String createdBy) {
        super(id, version, createdAt, createdBy);
    }

    protected void registerEvent(DomainEvent domainEvent) {
        domainEvents.add(domainEvent);
    }

    public List<DomainEvent> pullDomainEvents() {
        List<DomainEvent> copy = List.copyOf(domainEvents);
        domainEvents.clear();
        return copy;
    }

    public List<DomainEvent> domainEventsView() {
        return Collections.unmodifiableList(domainEvents);
    }
}
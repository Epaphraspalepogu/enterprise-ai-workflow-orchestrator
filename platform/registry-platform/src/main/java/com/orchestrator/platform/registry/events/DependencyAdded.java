package com.orchestrator.platform.registry.events;

import com.orchestrator.platform.registry.domain.RegistryReference;

import java.time.Instant;

public record DependencyAdded(String eventId, RegistryReference reference, Instant occurredAt, String actorId, RegistryReference dependency) implements RegistryEvent {
    @Override
    public String eventName() {
        return "registry.dependency.added";
    }
}
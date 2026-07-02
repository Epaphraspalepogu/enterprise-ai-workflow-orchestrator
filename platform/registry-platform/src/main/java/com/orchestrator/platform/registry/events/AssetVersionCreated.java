package com.orchestrator.platform.registry.events;

import com.orchestrator.platform.registry.domain.RegistryReference;

import java.time.Instant;

public record AssetVersionCreated(String eventId, RegistryReference reference, Instant occurredAt, String actorId) implements RegistryEvent {
    @Override
    public String eventName() {
        return "registry.asset.version.created";
    }
}
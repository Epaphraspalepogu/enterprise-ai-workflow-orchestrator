package com.orchestrator.platform.registry.events;

import com.orchestrator.platform.registry.domain.RegistryReference;

import java.time.Instant;

public record AssetDiscovered(String eventId, RegistryReference reference, Instant occurredAt, String actorId, String query) implements RegistryEvent {
    @Override
    public String eventName() {
        return "registry.asset.discovered";
    }
}
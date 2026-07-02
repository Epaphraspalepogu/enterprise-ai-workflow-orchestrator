package com.orchestrator.platform.registry.events;

import com.orchestrator.platform.registry.domain.RegistryReference;

import java.time.Instant;

public record PolicyDetached(String eventId, RegistryReference reference, Instant occurredAt, String actorId, RegistryReference policyReference) implements RegistryEvent {
    @Override
    public String eventName() {
        return "registry.policy.detached";
    }
}
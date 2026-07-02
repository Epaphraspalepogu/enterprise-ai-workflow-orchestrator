package com.orchestrator.platform.registry.events;

import com.orchestrator.platform.registry.domain.RegistryReference;

import java.time.Instant;

public interface RegistryEvent {
    String eventId();

    String eventName();

    RegistryReference reference();

    Instant occurredAt();
}
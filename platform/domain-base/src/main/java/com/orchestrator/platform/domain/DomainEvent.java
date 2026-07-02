package com.orchestrator.platform.domain;

import java.time.Instant;

public interface DomainEvent {
    String eventName();

    Instant occurredAt();
}
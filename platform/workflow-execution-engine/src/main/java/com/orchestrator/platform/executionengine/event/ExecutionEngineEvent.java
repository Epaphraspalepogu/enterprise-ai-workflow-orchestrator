package com.orchestrator.platform.executionengine.event;

import java.time.Instant;

public interface ExecutionEngineEvent {
    String executionId();

    Instant occurredAt();
}
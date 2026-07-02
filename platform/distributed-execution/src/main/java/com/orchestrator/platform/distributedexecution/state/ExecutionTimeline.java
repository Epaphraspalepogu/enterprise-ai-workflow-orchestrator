package com.orchestrator.platform.distributedexecution.state;

import java.time.Instant;
import java.util.List;

public record ExecutionTimeline(Instant startedAt, Instant updatedAt, List<String> milestones) {
    public ExecutionTimeline {
        milestones = milestones == null ? List.of() : List.copyOf(milestones);
    }
}
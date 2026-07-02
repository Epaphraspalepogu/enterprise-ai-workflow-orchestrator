package com.orchestrator.platform.distributedexecution.state;

import java.util.List;

public record ExecutionHistory(List<String> events) {
    public ExecutionHistory {
        events = events == null ? List.of() : List.copyOf(events);
    }
}
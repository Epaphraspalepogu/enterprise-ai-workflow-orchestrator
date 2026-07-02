package com.orchestrator.platform.distributedexecution.state;

import java.util.List;

public record ExecutionJournal(List<String> entries) {
    public ExecutionJournal {
        entries = entries == null ? List.of() : List.copyOf(entries);
    }
}
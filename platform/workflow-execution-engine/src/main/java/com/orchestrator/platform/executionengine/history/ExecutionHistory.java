package com.orchestrator.platform.executionengine.history;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ExecutionHistory {

    private final List<ExecutionHistoryEntry> entries = new ArrayList<>();

    public void append(ExecutionHistoryEntry entry) {
        entries.add(entry);
    }

    public List<ExecutionHistoryEntry> entries() {
        return Collections.unmodifiableList(entries);
    }
}
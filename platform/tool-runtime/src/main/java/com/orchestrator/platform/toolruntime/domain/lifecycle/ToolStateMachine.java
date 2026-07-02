package com.orchestrator.platform.toolruntime.domain.lifecycle;

import com.orchestrator.platform.toolruntime.domain.model.ToolState;

import java.util.Map;
import java.util.Set;

public final class ToolStateMachine {

    private static final Map<ToolState, Set<ToolState>> ALLOWED = Map.of(
            ToolState.CREATED, Set.of(ToolState.INITIALIZED, ToolState.CANCELLED),
            ToolState.INITIALIZED, Set.of(ToolState.READY, ToolState.FAILED, ToolState.CANCELLED),
            ToolState.READY, Set.of(ToolState.EXECUTING, ToolState.CANCELLED),
            ToolState.EXECUTING, Set.of(ToolState.WAITING, ToolState.RETRYING, ToolState.COMPLETED, ToolState.FAILED, ToolState.CANCELLED),
            ToolState.WAITING, Set.of(ToolState.EXECUTING, ToolState.CANCELLED),
            ToolState.RETRYING, Set.of(ToolState.EXECUTING, ToolState.FAILED, ToolState.CANCELLED),
            ToolState.COMPLETED, Set.of(),
            ToolState.FAILED, Set.of(ToolState.RETRYING, ToolState.CANCELLED),
            ToolState.CANCELLED, Set.of()
    );

    public boolean canTransition(ToolState from, ToolState to) {
        return ALLOWED.getOrDefault(from, Set.of()).contains(to);
    }

    public ToolState transition(ToolState from, ToolState to) {
        if (!canTransition(from, to)) {
            throw new IllegalStateException("invalid tool transition: " + from + " -> " + to);
        }
        return to;
    }
}
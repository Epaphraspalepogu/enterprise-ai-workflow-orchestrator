package com.orchestrator.platform.agentruntime.domain.lifecycle;

import com.orchestrator.platform.agentruntime.domain.model.AgentState;

import java.util.Map;
import java.util.Set;

public final class AgentStateMachine {

        private static final Map<AgentState, Set<AgentState>> ALLOWED_TRANSITIONS = Map.ofEntries(
            Map.entry(AgentState.CREATED, Set.of(AgentState.INITIALIZED, AgentState.CANCELLED)),
            Map.entry(AgentState.INITIALIZED, Set.of(AgentState.READY, AgentState.FAILED, AgentState.CANCELLED)),
            Map.entry(AgentState.READY, Set.of(AgentState.RUNNING, AgentState.CANCELLED)),
            Map.entry(AgentState.RUNNING, Set.of(
                    AgentState.WAITING,
                    AgentState.TOOL_CALL,
                    AgentState.MEMORY_LOOKUP,
                    AgentState.MODEL_INFERENCE,
                    AgentState.VALIDATION,
                    AgentState.RETRYING,
                    AgentState.COMPLETED,
                    AgentState.FAILED,
                AgentState.CANCELLED)),
            Map.entry(AgentState.WAITING, Set.of(AgentState.RUNNING, AgentState.CANCELLED)),
            Map.entry(AgentState.TOOL_CALL, Set.of(AgentState.RUNNING, AgentState.FAILED, AgentState.RETRYING, AgentState.CANCELLED)),
            Map.entry(AgentState.MEMORY_LOOKUP, Set.of(AgentState.RUNNING, AgentState.FAILED, AgentState.RETRYING, AgentState.CANCELLED)),
            Map.entry(AgentState.MODEL_INFERENCE, Set.of(AgentState.VALIDATION, AgentState.FAILED, AgentState.RETRYING, AgentState.CANCELLED)),
            Map.entry(AgentState.VALIDATION, Set.of(AgentState.COMPLETED, AgentState.FAILED, AgentState.RETRYING, AgentState.CANCELLED)),
            Map.entry(AgentState.RETRYING, Set.of(AgentState.RUNNING, AgentState.FAILED, AgentState.CANCELLED)),
            Map.entry(AgentState.COMPLETED, Set.of()),
            Map.entry(AgentState.FAILED, Set.of(AgentState.RETRYING, AgentState.CANCELLED)),
            Map.entry(AgentState.CANCELLED, Set.of())
    );

    public boolean canTransition(AgentState from, AgentState to) {
        return ALLOWED_TRANSITIONS.getOrDefault(from, Set.of()).contains(to);
    }

    public AgentState transition(AgentState from, AgentState to) {
        if (!canTransition(from, to)) {
            throw new IllegalStateException("invalid agent lifecycle transition: " + from + " -> " + to);
        }
        return to;
    }
}
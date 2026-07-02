package com.orchestrator.platform.executionengine.state;

import java.util.Map;
import java.util.Set;

public final class ExecutionStateMachine {

    private static final Map<ExecutionEngineState, Set<ExecutionEngineState>> ALLOWED = Map.ofEntries(
        Map.entry(ExecutionEngineState.CREATED, Set.of(ExecutionEngineState.VALIDATING, ExecutionEngineState.CANCELLED)),
        Map.entry(ExecutionEngineState.VALIDATING, Set.of(ExecutionEngineState.READY, ExecutionEngineState.FAILED, ExecutionEngineState.CANCELLED)),
        Map.entry(ExecutionEngineState.READY, Set.of(ExecutionEngineState.RUNNING, ExecutionEngineState.CANCELLED)),
        Map.entry(ExecutionEngineState.RUNNING, Set.of(
                    ExecutionEngineState.WAITING,
                    ExecutionEngineState.PAUSED,
                    ExecutionEngineState.RETRYING,
                    ExecutionEngineState.FAILED,
                    ExecutionEngineState.CANCELLED,
                    ExecutionEngineState.TIMED_OUT,
                    ExecutionEngineState.COMPLETED,
                    ExecutionEngineState.COMPENSATING
        )),
        Map.entry(ExecutionEngineState.WAITING, Set.of(ExecutionEngineState.RUNNING, ExecutionEngineState.PAUSED, ExecutionEngineState.CANCELLED, ExecutionEngineState.TIMED_OUT)),
        Map.entry(ExecutionEngineState.PAUSED, Set.of(ExecutionEngineState.RUNNING, ExecutionEngineState.CANCELLED)),
        Map.entry(ExecutionEngineState.RETRYING, Set.of(ExecutionEngineState.RUNNING, ExecutionEngineState.FAILED, ExecutionEngineState.TIMED_OUT)),
        Map.entry(ExecutionEngineState.FAILED, Set.of(ExecutionEngineState.RETRYING, ExecutionEngineState.COMPENSATING, ExecutionEngineState.ROLLED_BACK)),
        Map.entry(ExecutionEngineState.COMPENSATING, Set.of(ExecutionEngineState.ROLLED_BACK, ExecutionEngineState.FAILED)),
        Map.entry(ExecutionEngineState.TIMED_OUT, Set.of(ExecutionEngineState.COMPENSATING, ExecutionEngineState.FAILED)),
        Map.entry(ExecutionEngineState.COMPLETED, Set.of()),
        Map.entry(ExecutionEngineState.CANCELLED, Set.of()),
        Map.entry(ExecutionEngineState.ROLLED_BACK, Set.of())
    );

    public ExecutionEngineState transition(ExecutionEngineState current, ExecutionEngineState target) {
        Set<ExecutionEngineState> allowedTargets = ALLOWED.getOrDefault(current, Set.of());
        if (!allowedTargets.contains(target)) {
            throw new IllegalStateException("invalid state transition: " + current + " -> " + target);
        }
        return target;
    }

    public boolean canTransition(ExecutionEngineState current, ExecutionEngineState target) {
        return ALLOWED.getOrDefault(current, Set.of()).contains(target);
    }
}
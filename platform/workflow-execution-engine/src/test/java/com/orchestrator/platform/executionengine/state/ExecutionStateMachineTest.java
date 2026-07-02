package com.orchestrator.platform.executionengine.state;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ExecutionStateMachineTest {

    private final ExecutionStateMachine stateMachine = new ExecutionStateMachine();

    @Test
    void shouldAllowRunningToCompletedTransition() {
        assertTrue(stateMachine.canTransition(ExecutionEngineState.RUNNING, ExecutionEngineState.COMPLETED));
    }

    @Test
    void shouldAllowWaitingToPausedTransition() {
        assertTrue(stateMachine.canTransition(ExecutionEngineState.WAITING, ExecutionEngineState.PAUSED));
    }

    @Test
    void shouldRejectCompletedToRunningTransition() {
        assertFalse(stateMachine.canTransition(ExecutionEngineState.COMPLETED, ExecutionEngineState.RUNNING));
        assertThrows(IllegalStateException.class,
                () -> stateMachine.transition(ExecutionEngineState.COMPLETED, ExecutionEngineState.RUNNING));
    }
}
package com.orchestrator.platform.toolruntime;

import com.orchestrator.platform.toolruntime.domain.lifecycle.ToolStateMachine;
import com.orchestrator.platform.toolruntime.domain.model.ToolState;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ToolLifecycleTest {

    private final ToolStateMachine stateMachine = new ToolStateMachine();

    @Test
    void shouldAllowValidTransitions() {
        assertTrue(stateMachine.canTransition(ToolState.CREATED, ToolState.INITIALIZED));
        assertTrue(stateMachine.canTransition(ToolState.READY, ToolState.EXECUTING));
        assertTrue(stateMachine.canTransition(ToolState.EXECUTING, ToolState.COMPLETED));
    }

    @Test
    void shouldRejectInvalidTransitions() {
        assertThrows(IllegalStateException.class,
                () -> stateMachine.transition(ToolState.CREATED, ToolState.COMPLETED));
    }
}
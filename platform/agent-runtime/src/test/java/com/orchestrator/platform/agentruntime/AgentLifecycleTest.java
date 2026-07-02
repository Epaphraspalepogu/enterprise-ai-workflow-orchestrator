package com.orchestrator.platform.agentruntime;

import com.orchestrator.platform.agentruntime.domain.lifecycle.AgentStateMachine;
import com.orchestrator.platform.agentruntime.domain.model.AgentState;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AgentLifecycleTest {

    private final AgentStateMachine stateMachine = new AgentStateMachine();

    @Test
    void shouldAllowValidTransitions() {
        assertTrue(stateMachine.canTransition(AgentState.CREATED, AgentState.INITIALIZED));
        assertTrue(stateMachine.canTransition(AgentState.MODEL_INFERENCE, AgentState.VALIDATION));
        assertTrue(stateMachine.canTransition(AgentState.VALIDATION, AgentState.COMPLETED));
    }

    @Test
    void shouldRejectInvalidTransition() {
        assertThrows(IllegalStateException.class,
                () -> stateMachine.transition(AgentState.CREATED, AgentState.COMPLETED));
    }
}
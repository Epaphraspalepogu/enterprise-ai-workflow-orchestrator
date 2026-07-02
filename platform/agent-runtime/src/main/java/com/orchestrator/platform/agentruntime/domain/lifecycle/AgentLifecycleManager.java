package com.orchestrator.platform.agentruntime.domain.lifecycle;

import com.orchestrator.platform.agentruntime.domain.model.AgentState;

public final class AgentLifecycleManager {

    private final AgentStateMachine stateMachine;
    private AgentState currentState;

    public AgentLifecycleManager(AgentStateMachine stateMachine) {
        this.stateMachine = stateMachine;
        this.currentState = AgentState.CREATED;
    }

    public AgentState currentState() {
        return currentState;
    }

    public void moveTo(AgentState targetState) {
        this.currentState = stateMachine.transition(currentState, targetState);
    }
}
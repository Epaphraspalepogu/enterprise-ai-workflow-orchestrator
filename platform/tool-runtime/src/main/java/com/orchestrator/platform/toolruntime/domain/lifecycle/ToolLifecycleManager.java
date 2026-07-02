package com.orchestrator.platform.toolruntime.domain.lifecycle;

import com.orchestrator.platform.toolruntime.domain.model.ToolState;

public final class ToolLifecycleManager {

    private final ToolStateMachine stateMachine;
    private ToolState state;

    public ToolLifecycleManager(ToolStateMachine stateMachine) {
        this.stateMachine = stateMachine;
        this.state = ToolState.CREATED;
    }

    public ToolState state() {
        return state;
    }

    public void moveTo(ToolState target) {
        this.state = stateMachine.transition(state, target);
    }
}
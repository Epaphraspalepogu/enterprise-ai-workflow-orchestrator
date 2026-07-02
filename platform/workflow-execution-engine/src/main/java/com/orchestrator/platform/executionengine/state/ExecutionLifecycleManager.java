package com.orchestrator.platform.executionengine.state;

public final class ExecutionLifecycleManager {

    private final ExecutionStateMachine stateMachine;
    private ExecutionEngineState currentState;

    public ExecutionLifecycleManager(ExecutionStateMachine stateMachine) {
        this.stateMachine = stateMachine;
        this.currentState = ExecutionEngineState.CREATED;
    }

    public ExecutionEngineState currentState() {
        return currentState;
    }

    public void moveTo(ExecutionEngineState target) {
        this.currentState = stateMachine.transition(currentState, target);
    }
}
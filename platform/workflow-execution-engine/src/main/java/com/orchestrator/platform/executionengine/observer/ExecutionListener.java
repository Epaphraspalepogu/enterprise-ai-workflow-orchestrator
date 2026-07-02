package com.orchestrator.platform.executionengine.observer;

import com.orchestrator.platform.executionengine.state.ExecutionEngineState;

public interface ExecutionListener {
    void onStateChanged(ExecutionEngineState from, ExecutionEngineState to);
}
package com.orchestrator.platform.executionengine.observer;

import com.orchestrator.platform.executionengine.event.ExecutionEngineEvent;

public interface ExecutionObserver {
    void onEvent(ExecutionEngineEvent event);
}
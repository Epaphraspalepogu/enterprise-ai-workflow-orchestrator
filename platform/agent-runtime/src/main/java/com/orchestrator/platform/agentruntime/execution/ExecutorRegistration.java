package com.orchestrator.platform.agentruntime.execution;

import com.orchestrator.platform.executionengine.interpreter.NodeExecutor;

import java.util.ArrayList;
import java.util.List;

public final class ExecutorRegistration {

    private ExecutorRegistration() {
    }

    public static List<NodeExecutor> register(List<NodeExecutor> existingExecutors, NodeExecutor additionalExecutor) {
        ArrayList<NodeExecutor> merged = new ArrayList<>(existingExecutors);
        merged.add(additionalExecutor);
        return List.copyOf(merged);
    }
}
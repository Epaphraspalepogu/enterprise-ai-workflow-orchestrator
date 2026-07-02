package com.orchestrator.platform.promptruntime.execution;

import com.orchestrator.platform.executionengine.interpreter.NodeExecutor;

import java.util.ArrayList;
import java.util.List;

public final class ExecutorRegistration {

    private ExecutorRegistration() {
    }

    public static List<NodeExecutor> register(List<NodeExecutor> existing, NodeExecutor promptNodeExecutor) {
        ArrayList<NodeExecutor> merged = new ArrayList<>(existing);
        merged.add(promptNodeExecutor);
        return List.copyOf(merged);
    }
}
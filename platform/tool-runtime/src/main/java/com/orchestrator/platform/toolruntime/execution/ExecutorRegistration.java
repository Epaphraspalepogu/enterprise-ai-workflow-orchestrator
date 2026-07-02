package com.orchestrator.platform.toolruntime.execution;

import com.orchestrator.platform.executionengine.interpreter.NodeExecutor;

import java.util.ArrayList;
import java.util.List;

public final class ExecutorRegistration {

    private ExecutorRegistration() {
    }

    public static List<NodeExecutor> register(List<NodeExecutor> existing, NodeExecutor toolNodeExecutor) {
        ArrayList<NodeExecutor> merged = new ArrayList<>(existing);
        merged.add(toolNodeExecutor);
        return List.copyOf(merged);
    }
}
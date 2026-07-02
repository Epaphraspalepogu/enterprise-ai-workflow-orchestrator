package com.orchestrator.platform.knowledgememoryruntime.execution;

import com.orchestrator.platform.executionengine.interpreter.NodeExecutor;

import java.util.ArrayList;
import java.util.List;

public final class ExecutorRegistration {

    private ExecutorRegistration() {
    }

    public static List<NodeExecutor> register(List<NodeExecutor> existing, List<NodeExecutor> additions) {
        ArrayList<NodeExecutor> merged = new ArrayList<>(existing);
        merged.addAll(additions);
        return List.copyOf(merged);
    }
}
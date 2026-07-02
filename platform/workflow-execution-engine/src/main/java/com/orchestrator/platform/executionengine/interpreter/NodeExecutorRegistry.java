package com.orchestrator.platform.executionengine.interpreter;

import com.orchestrator.platform.coredomain.workflow.WorkflowNode;

import java.util.List;

public final class NodeExecutorRegistry {

    private final List<NodeExecutor> executors;

    public NodeExecutorRegistry(List<NodeExecutor> executors) {
        this.executors = List.copyOf(executors);
    }

    public NodeExecutor resolve(WorkflowNode node) {
        return executors.stream()
                .filter(executor -> executor.supports(node))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("no executor registered for node: " + node.nodeId().value()));
    }
}
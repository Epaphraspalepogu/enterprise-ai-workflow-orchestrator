package com.orchestrator.platform.executionengine.executor;

import com.orchestrator.platform.coredomain.workflow.WorkflowNode;
import com.orchestrator.platform.executionengine.context.ExecutionContext;
import com.orchestrator.platform.executionengine.interpreter.NodeExecutionResult;
import com.orchestrator.platform.executionengine.interpreter.NodeExecutor;

import java.util.Map;

public final class DefaultNodeExecutor implements NodeExecutor {
    @Override
    public boolean supports(WorkflowNode node) {
        return true;
    }

    @Override
    public NodeExecutionResult execute(WorkflowNode node, ExecutionContext context) {
        return NodeExecutionResult.success(Map.of("lastExecutedNode", node.nodeId().value()));
    }
}
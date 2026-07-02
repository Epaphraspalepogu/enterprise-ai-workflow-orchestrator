package com.orchestrator.platform.executionengine.executor;

import com.orchestrator.platform.coredomain.valueobject.NodeType;
import com.orchestrator.platform.coredomain.workflow.WorkflowNode;
import com.orchestrator.platform.executionengine.context.ExecutionContext;
import com.orchestrator.platform.executionengine.interpreter.NodeExecutionResult;
import com.orchestrator.platform.executionengine.interpreter.NodeExecutor;

public final class StartEndNodeExecutor implements NodeExecutor {
    @Override
    public boolean supports(WorkflowNode node) {
        return node.type() == NodeType.START || node.type() == NodeType.END;
    }

    @Override
    public NodeExecutionResult execute(WorkflowNode node, ExecutionContext context) {
        return NodeExecutionResult.success(java.util.Map.of());
    }
}
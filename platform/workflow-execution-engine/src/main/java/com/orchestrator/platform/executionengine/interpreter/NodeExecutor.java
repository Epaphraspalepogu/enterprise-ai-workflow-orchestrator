package com.orchestrator.platform.executionengine.interpreter;

import com.orchestrator.platform.coredomain.workflow.WorkflowNode;
import com.orchestrator.platform.executionengine.context.ExecutionContext;

public interface NodeExecutor {
    boolean supports(WorkflowNode node);

    NodeExecutionResult execute(WorkflowNode node, ExecutionContext context);
}
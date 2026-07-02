package com.orchestrator.platform.executionengine.interpreter;

import com.orchestrator.platform.coredomain.workflow.WorkflowNode;
import com.orchestrator.platform.executionengine.context.ExecutionContext;

public interface NodeExecutionValidator {
    void validate(WorkflowNode node, ExecutionContext context);
}
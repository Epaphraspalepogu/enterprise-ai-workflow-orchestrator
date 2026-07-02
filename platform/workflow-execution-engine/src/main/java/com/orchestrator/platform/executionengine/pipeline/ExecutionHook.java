package com.orchestrator.platform.executionengine.pipeline;

import com.orchestrator.platform.coredomain.workflow.WorkflowNode;
import com.orchestrator.platform.executionengine.context.ExecutionContext;
import com.orchestrator.platform.executionengine.interpreter.NodeExecutionResult;

public interface ExecutionHook {
    default void beforeNode(WorkflowNode node, ExecutionContext context) {
    }

    default void afterNode(WorkflowNode node, ExecutionContext context, NodeExecutionResult result) {
    }
}
package com.orchestrator.platform.executionengine.pipeline;

import com.orchestrator.platform.coredomain.workflow.WorkflowNode;
import com.orchestrator.platform.executionengine.context.ExecutionContext;
import com.orchestrator.platform.executionengine.interpreter.NodeExecutionResult;

@FunctionalInterface
public interface ExecutionMiddleware {
    NodeExecutionResult invoke(WorkflowNode node, ExecutionContext context, Next next);

    @FunctionalInterface
    interface Next {
        NodeExecutionResult proceed(WorkflowNode node, ExecutionContext context);
    }
}
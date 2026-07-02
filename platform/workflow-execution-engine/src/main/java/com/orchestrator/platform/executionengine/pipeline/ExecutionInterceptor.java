package com.orchestrator.platform.executionengine.pipeline;

import com.orchestrator.platform.coredomain.workflow.WorkflowNode;
import com.orchestrator.platform.executionengine.context.ExecutionContext;
import com.orchestrator.platform.executionengine.interpreter.NodeExecutionResult;

public interface ExecutionInterceptor {
    default void before(WorkflowNode node, ExecutionContext context) {
    }

    default void after(WorkflowNode node, ExecutionContext context, NodeExecutionResult result) {
    }

    default void onError(WorkflowNode node, ExecutionContext context, Throwable error) {
    }
}
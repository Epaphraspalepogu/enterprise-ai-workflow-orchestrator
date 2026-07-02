package com.orchestrator.platform.apiplatform.integration;

import com.orchestrator.platform.coredomain.workflow.WorkflowVersion;
import com.orchestrator.platform.executionengine.context.ExecutionMetadata;
import com.orchestrator.platform.executionengine.policy.EngineExecutionPolicy;
import com.orchestrator.platform.executionengine.service.WorkflowExecutionResult;

import java.util.Map;

public interface ExecutionEngineGateway {
    WorkflowExecutionResult execute(WorkflowVersion version, ExecutionMetadata metadata, Map<String, Object> variables, EngineExecutionPolicy policy);
}
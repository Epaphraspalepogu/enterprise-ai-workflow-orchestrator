package com.orchestrator.platform.toolruntime.runtime;

import com.orchestrator.platform.toolruntime.domain.model.ToolExecutionResult;
import com.orchestrator.platform.toolruntime.domain.model.ToolRequest;

public interface ToolRuntime {
    ToolExecutionResult execute(ToolRequest request);
}
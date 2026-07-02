package com.orchestrator.platform.toolruntime.validation;

import com.orchestrator.platform.toolruntime.domain.model.ToolRequest;

public interface ParameterValidator {
    void validate(ToolRequest request);
}
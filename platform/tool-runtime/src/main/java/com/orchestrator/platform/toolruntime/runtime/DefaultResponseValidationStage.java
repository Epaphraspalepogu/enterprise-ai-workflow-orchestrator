package com.orchestrator.platform.toolruntime.runtime;

import com.orchestrator.platform.toolruntime.domain.model.ToolRequest;
import com.orchestrator.platform.toolruntime.domain.model.ToolResponse;
import com.orchestrator.platform.toolruntime.pipeline.ResponseValidationStage;
import com.orchestrator.platform.toolruntime.validation.ResponseValidator;

import java.util.List;

public final class DefaultResponseValidationStage implements ResponseValidationStage {

    private final List<ResponseValidator> validators;

    public DefaultResponseValidationStage(List<ResponseValidator> validators) {
        this.validators = List.copyOf(validators);
    }

    @Override
    public void validate(ToolRequest request, ToolResponse response) {
        validators.forEach(validator -> validator.validate(request, response));
    }
}
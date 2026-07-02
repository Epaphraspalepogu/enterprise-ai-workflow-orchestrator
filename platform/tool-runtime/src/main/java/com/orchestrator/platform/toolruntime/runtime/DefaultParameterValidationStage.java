package com.orchestrator.platform.toolruntime.runtime;

import com.orchestrator.platform.toolruntime.domain.model.ToolRequest;
import com.orchestrator.platform.toolruntime.pipeline.ParameterValidationStage;
import com.orchestrator.platform.toolruntime.validation.ParameterValidator;

import java.util.List;

public final class DefaultParameterValidationStage implements ParameterValidationStage {

    private final List<ParameterValidator> validators;

    public DefaultParameterValidationStage(List<ParameterValidator> validators) {
        this.validators = List.copyOf(validators);
    }

    @Override
    public void validate(ToolRequest request) {
        validators.forEach(validator -> validator.validate(request));
    }
}
package com.orchestrator.platform.agentruntime.runtime;

import com.orchestrator.platform.agentruntime.application.pipeline.OutputValidationStage;
import com.orchestrator.platform.agentruntime.domain.model.AgentOutput;
import com.orchestrator.platform.agentruntime.guardrail.OutputValidation;

import java.util.List;

public final class DefaultOutputValidationStage implements OutputValidationStage {

    private final List<OutputValidation> validators;

    public DefaultOutputValidationStage(List<OutputValidation> validators) {
        this.validators = List.copyOf(validators);
    }

    @Override
    public void validate(AgentOutput output) {
        validators.forEach(validator -> validator.validate(output));
    }
}
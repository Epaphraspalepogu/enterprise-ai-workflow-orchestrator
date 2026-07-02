package com.orchestrator.platform.agentruntime.application.pipeline;

import com.orchestrator.platform.agentruntime.domain.model.AgentOutput;

public interface OutputValidationStage {
    void validate(AgentOutput output);
}
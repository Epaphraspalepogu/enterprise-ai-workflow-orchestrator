package com.orchestrator.platform.agentruntime.guardrail;

import com.orchestrator.platform.agentruntime.domain.model.AgentOutput;

public interface OutputValidation {
    void validate(AgentOutput output);
}
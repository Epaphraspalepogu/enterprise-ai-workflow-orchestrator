package com.orchestrator.platform.agentruntime.guardrail;

import com.orchestrator.platform.agentruntime.domain.model.AgentInput;

public interface InputValidation {
    void validate(AgentInput input);
}
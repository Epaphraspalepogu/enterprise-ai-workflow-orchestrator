package com.orchestrator.platform.agentruntime.application.pipeline;

import com.orchestrator.platform.agentruntime.domain.model.AgentDefinition;
import com.orchestrator.platform.agentruntime.domain.model.AgentInput;
import com.orchestrator.platform.agentruntime.policy.PolicyDecision;

import java.util.List;

public interface PolicyEvaluationStage {
    List<PolicyDecision> evaluate(AgentDefinition definition, AgentInput input);
}
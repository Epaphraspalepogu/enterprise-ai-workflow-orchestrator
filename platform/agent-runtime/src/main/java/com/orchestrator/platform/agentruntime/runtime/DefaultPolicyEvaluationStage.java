package com.orchestrator.platform.agentruntime.runtime;

import com.orchestrator.platform.agentruntime.application.pipeline.PolicyEvaluationStage;
import com.orchestrator.platform.agentruntime.domain.model.AgentDefinition;
import com.orchestrator.platform.agentruntime.domain.model.AgentInput;
import com.orchestrator.platform.agentruntime.policy.CompositePolicyEngine;
import com.orchestrator.platform.agentruntime.policy.PolicyContext;
import com.orchestrator.platform.agentruntime.policy.PolicyDecision;

import java.util.List;
import java.util.Map;

public final class DefaultPolicyEvaluationStage implements PolicyEvaluationStage {

    private final CompositePolicyEngine policyEngine;

    public DefaultPolicyEvaluationStage(CompositePolicyEngine policyEngine) {
        this.policyEngine = policyEngine;
    }

    @Override
    public List<PolicyDecision> evaluate(AgentDefinition definition, AgentInput input) {
        return policyEngine.evaluate(new PolicyContext(definition, input, Map.of()));
    }
}
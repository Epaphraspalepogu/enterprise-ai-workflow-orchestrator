package com.orchestrator.platform.toolruntime.runtime;

import com.orchestrator.platform.toolruntime.domain.model.ToolRequest;
import com.orchestrator.platform.toolruntime.pipeline.PolicyEvaluationStage;
import com.orchestrator.platform.toolruntime.policy.CompositeToolPolicyEngine;
import com.orchestrator.platform.toolruntime.policy.PolicyDecision;
import com.orchestrator.platform.toolruntime.policy.ToolPolicyContext;

import java.util.List;

public final class DefaultPolicyEvaluationStage implements PolicyEvaluationStage {

    private final CompositeToolPolicyEngine policyEngine;

    public DefaultPolicyEvaluationStage(CompositeToolPolicyEngine policyEngine) {
        this.policyEngine = policyEngine;
    }

    @Override
    public List<PolicyDecision> evaluate(ToolRequest request) {
        return policyEngine.evaluate(new ToolPolicyContext(request));
    }
}
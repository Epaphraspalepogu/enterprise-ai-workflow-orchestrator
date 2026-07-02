package com.orchestrator.platform.knowledgememoryruntime.runtime;

import com.orchestrator.platform.knowledgememoryruntime.context.RuntimeContext;
import com.orchestrator.platform.knowledgememoryruntime.policies.CompositePolicyEngine;
import com.orchestrator.platform.knowledgememoryruntime.policies.PolicyContext;
import com.orchestrator.platform.knowledgememoryruntime.retrieval.PolicyEvaluationStage;

public final class DefaultPolicyEvaluationStage implements PolicyEvaluationStage {

    private final CompositePolicyEngine policyEngine;

    public DefaultPolicyEvaluationStage(CompositePolicyEngine policyEngine) {
        this.policyEngine = policyEngine;
    }

    @Override
    public RuntimeContext evaluate(RuntimeContext runtimeContext) {
        policyEngine.evaluate(new PolicyContext(runtimeContext));
        return runtimeContext;
    }
}
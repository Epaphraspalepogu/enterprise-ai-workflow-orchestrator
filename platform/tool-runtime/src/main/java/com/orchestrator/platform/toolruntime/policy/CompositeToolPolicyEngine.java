package com.orchestrator.platform.toolruntime.policy;

import java.util.List;

public final class CompositeToolPolicyEngine {

    private final List<ToolPolicy> policies;

    public CompositeToolPolicyEngine(List<ToolPolicy> policies) {
        this.policies = List.copyOf(policies);
    }

    public List<PolicyDecision> evaluate(ToolPolicyContext context) {
        List<PolicyDecision> decisions = policies.stream().map(policy -> policy.evaluate(context)).toList();
        decisions.stream().filter(decision -> !decision.allowed()).findFirst().ifPresent(decision -> {
            throw new IllegalStateException("policy denied: " + decision.policyName() + " - " + decision.reason());
        });
        return decisions;
    }
}
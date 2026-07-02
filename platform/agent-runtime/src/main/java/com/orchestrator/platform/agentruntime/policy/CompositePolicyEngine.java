package com.orchestrator.platform.agentruntime.policy;

import java.util.List;

public final class CompositePolicyEngine {

    private final List<AgentPolicy> policies;

    public CompositePolicyEngine(List<AgentPolicy> policies) {
        this.policies = List.copyOf(policies);
    }

    public List<PolicyDecision> evaluate(PolicyContext context) {
        List<PolicyDecision> decisions = policies.stream().map(policy -> policy.evaluate(context)).toList();
        decisions.stream()
                .filter(decision -> !decision.allowed())
                .findFirst()
                .ifPresent(decision -> {
                    throw new IllegalStateException("policy denied: " + decision.policyName() + " - " + decision.reason());
                });
        return decisions;
    }
}
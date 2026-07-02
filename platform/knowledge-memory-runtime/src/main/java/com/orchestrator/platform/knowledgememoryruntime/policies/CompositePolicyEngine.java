package com.orchestrator.platform.knowledgememoryruntime.policies;

import java.util.List;

public final class CompositePolicyEngine {

    private final List<RuntimePolicy> policies;

    public CompositePolicyEngine(List<RuntimePolicy> policies) {
        this.policies = List.copyOf(policies);
    }

    public void evaluate(PolicyContext context) {
        policies.stream()
                .map(policy -> policy.evaluate(context))
                .filter(decision -> !decision.allowed())
                .findFirst()
                .ifPresent(decision -> {
                    throw new IllegalStateException("policy denied: " + decision.policyName() + " - " + decision.reason());
                });
    }
}
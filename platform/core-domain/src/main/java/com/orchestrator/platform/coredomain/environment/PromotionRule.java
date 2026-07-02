package com.orchestrator.platform.coredomain.environment;

import com.orchestrator.platform.coredomain.valueobject.EnvironmentName;

public record PromotionRule(EnvironmentName from, EnvironmentName to, boolean requiresApproval) {
    public PromotionRule {
        if (from == null || to == null) {
            throw new IllegalArgumentException("promotion rule environments are required");
        }
        if (from == to) {
            throw new IllegalArgumentException("promotion rule requires different from and to environments");
        }
    }
}
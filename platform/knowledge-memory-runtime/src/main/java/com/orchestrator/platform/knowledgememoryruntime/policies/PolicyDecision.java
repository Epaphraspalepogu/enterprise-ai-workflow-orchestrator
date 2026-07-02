package com.orchestrator.platform.knowledgememoryruntime.policies;

public record PolicyDecision(boolean allowed, String policyName, String reason) {
    public static PolicyDecision allow(String policyName) {
        return new PolicyDecision(true, policyName, "allowed");
    }

    public static PolicyDecision deny(String policyName, String reason) {
        return new PolicyDecision(false, policyName, reason);
    }
}
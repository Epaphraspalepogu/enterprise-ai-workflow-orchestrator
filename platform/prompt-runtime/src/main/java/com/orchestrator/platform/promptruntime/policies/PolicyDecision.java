package com.orchestrator.platform.promptruntime.policies;

public record PolicyDecision(boolean allowed, String policyName, String reason) {
    public static PolicyDecision allow(String name) {
        return new PolicyDecision(true, name, "allowed");
    }

    public static PolicyDecision deny(String name, String reason) {
        return new PolicyDecision(false, name, reason);
    }
}
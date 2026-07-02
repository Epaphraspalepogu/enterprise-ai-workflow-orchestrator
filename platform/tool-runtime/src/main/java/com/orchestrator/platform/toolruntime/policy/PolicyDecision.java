package com.orchestrator.platform.toolruntime.policy;

public record PolicyDecision(boolean allowed, String policyName, String reason) {
    public static PolicyDecision allow(String name) {
        return new PolicyDecision(true, name, "allowed");
    }

    public static PolicyDecision deny(String name, String reason) {
        return new PolicyDecision(false, name, reason);
    }
}
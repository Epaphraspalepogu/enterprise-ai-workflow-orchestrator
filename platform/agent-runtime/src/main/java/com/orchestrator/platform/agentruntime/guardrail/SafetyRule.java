package com.orchestrator.platform.agentruntime.guardrail;

public interface SafetyRule {
    String name();

    void enforce(String content);
}
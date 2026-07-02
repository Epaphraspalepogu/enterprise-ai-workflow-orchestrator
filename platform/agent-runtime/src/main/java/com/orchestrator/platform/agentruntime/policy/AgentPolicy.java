package com.orchestrator.platform.agentruntime.policy;

public interface AgentPolicy {
    String name();

    PolicyDecision evaluate(PolicyContext context);
}
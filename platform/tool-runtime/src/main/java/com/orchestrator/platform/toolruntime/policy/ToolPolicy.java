package com.orchestrator.platform.toolruntime.policy;

public interface ToolPolicy {
    String name();

    PolicyDecision evaluate(ToolPolicyContext context);
}
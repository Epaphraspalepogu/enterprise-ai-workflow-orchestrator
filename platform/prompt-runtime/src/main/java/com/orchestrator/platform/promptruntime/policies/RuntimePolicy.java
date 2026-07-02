package com.orchestrator.platform.promptruntime.policies;

public interface RuntimePolicy {
    String name();

    PolicyDecision evaluate(PolicyContext context);
}
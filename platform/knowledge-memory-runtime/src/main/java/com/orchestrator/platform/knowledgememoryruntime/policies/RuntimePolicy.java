package com.orchestrator.platform.knowledgememoryruntime.policies;

public interface RuntimePolicy {
    String name();

    PolicyDecision evaluate(PolicyContext context);
}
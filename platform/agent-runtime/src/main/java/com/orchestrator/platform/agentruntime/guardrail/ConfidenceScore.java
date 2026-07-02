package com.orchestrator.platform.agentruntime.guardrail;

public interface ConfidenceScore {
    double score(String content);
}
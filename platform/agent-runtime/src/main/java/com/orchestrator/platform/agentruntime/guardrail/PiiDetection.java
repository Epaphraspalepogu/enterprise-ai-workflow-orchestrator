package com.orchestrator.platform.agentruntime.guardrail;

public interface PiiDetection {
    boolean containsPii(String content);
}
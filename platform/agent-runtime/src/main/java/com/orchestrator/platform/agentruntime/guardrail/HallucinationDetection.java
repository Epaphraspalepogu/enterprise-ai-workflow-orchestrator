package com.orchestrator.platform.agentruntime.guardrail;

public interface HallucinationDetection {
    boolean isHallucinated(String content);
}
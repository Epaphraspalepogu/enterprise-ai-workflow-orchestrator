package com.orchestrator.platform.agentruntime.guardrail;

public interface ContentFilter {
    String filter(String content);
}
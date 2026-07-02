package com.orchestrator.platform.agentruntime.observability;

public interface RuntimeTracing {
    void annotate(String traceId, String key, String value);
}
package com.orchestrator.platform.toolruntime.observability;

public interface ProviderUsageTelemetry {
    void recordProviderUsage(String providerId, String toolId);
}
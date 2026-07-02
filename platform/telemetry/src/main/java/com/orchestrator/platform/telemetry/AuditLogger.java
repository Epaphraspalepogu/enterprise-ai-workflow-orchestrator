package com.orchestrator.platform.telemetry;

public interface AuditLogger {
    void audit(String action, String tenantId, String actor, String resourceId);
}
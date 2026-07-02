package com.orchestrator.platform.workflowdefinition.port;

import java.time.Instant;
import java.util.Map;

public interface AuditRepository {
    void append(AuditEntry entry);

    record AuditEntry(String action, String workflowId, String actor, Instant occurredAt, Map<String, Object> metadata) {
    }
}
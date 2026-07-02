package com.orchestrator.platform.registry.governance;

import java.time.Instant;
import java.util.Map;

public record AuditRecord(String action, String actorId, Instant timestamp, Map<String, String> details) {
}
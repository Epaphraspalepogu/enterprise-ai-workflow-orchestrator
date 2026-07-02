package com.orchestrator.platform.promptruntime.governance;

import java.time.Instant;

public record AuditTrailEntry(String actor, String action, String details, Instant occurredAt) {
}
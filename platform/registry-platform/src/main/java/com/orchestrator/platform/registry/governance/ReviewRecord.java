package com.orchestrator.platform.registry.governance;

import java.time.Instant;

public record ReviewRecord(String reviewerId, String status, String comments, Instant reviewedAt) {
}
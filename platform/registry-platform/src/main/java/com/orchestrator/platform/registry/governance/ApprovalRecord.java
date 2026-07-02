package com.orchestrator.platform.registry.governance;

import java.time.Instant;

public record ApprovalRecord(String approverId, String comments, Instant approvedAt) {
}
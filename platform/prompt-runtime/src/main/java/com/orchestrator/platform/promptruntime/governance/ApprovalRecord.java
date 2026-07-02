package com.orchestrator.platform.promptruntime.governance;

import java.time.Instant;

public record ApprovalRecord(String approver, String decision, String comment, Instant decidedAt) {
}
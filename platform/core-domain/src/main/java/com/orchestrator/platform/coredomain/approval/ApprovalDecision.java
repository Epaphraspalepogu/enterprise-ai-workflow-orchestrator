package com.orchestrator.platform.coredomain.approval;

import com.orchestrator.platform.coredomain.valueobject.ApprovalStatus;
import com.orchestrator.platform.coredomain.valueobject.UserId;

import java.time.Instant;

public record ApprovalDecision(ApprovalStatus decision, UserId decidedBy, String comment, Instant decidedAt) {
    public ApprovalDecision {
        if (decision == null || decidedBy == null || decidedAt == null) {
            throw new IllegalArgumentException("decision payload must be complete");
        }
    }
}
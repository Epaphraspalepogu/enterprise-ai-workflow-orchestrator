package com.orchestrator.platform.coredomain.approval;

import com.orchestrator.platform.common.id.EntityId;
import com.orchestrator.platform.coredomain.event.DomainEvents;
import com.orchestrator.platform.coredomain.valueobject.ApprovalStatus;
import com.orchestrator.platform.coredomain.valueobject.ExecutionId;
import com.orchestrator.platform.coredomain.valueobject.UserId;
import com.orchestrator.platform.domain.AggregateRoot;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import static com.orchestrator.platform.coredomain.internal.DomainAssertions.requireNonBlank;

public final class ApprovalAggregate extends AggregateRoot {

    private final String approvalId;
    private final ExecutionId executionId;
    private final List<UserId> reviewers;
    private final List<ApprovalDecision> decisionHistory;
    private ApprovalStatus status;
    private String latestComment;

    public ApprovalAggregate(String approvalId,
                             ExecutionId executionId,
                             List<UserId> reviewers,
                             Instant createdAt) {
        super(new EntityId(approvalId), 0L, createdAt, "system");
        this.approvalId = requireNonBlank(approvalId, "approvalId");
        this.executionId = executionId;
        this.reviewers = List.copyOf(reviewers);
        this.decisionHistory = new ArrayList<>();
        if (reviewers.isEmpty()) {
            throw new IllegalStateException("approval policies must have reviewers");
        }
        this.status = ApprovalStatus.PENDING;
        registerEvent(new DomainEvents.ApprovalRequested(approvalId, executionId.value(), "tenant", "workspace", "project", createdAt));
    }

    public void approve(UserId approver, String comment, Instant when) {
        assertPending();
        latestComment = requireNonBlank(comment, "comment");
        status = ApprovalStatus.APPROVED;
        decisionHistory.add(new ApprovalDecision(status, approver, comment, when));
        registerEvent(new DomainEvents.ApprovalGranted(approvalId, status, "tenant", "workspace", "project", when));
    }

    public void reject(UserId approver, String comment, Instant when) {
        assertPending();
        latestComment = requireNonBlank(comment, "comment");
        status = ApprovalStatus.REJECTED;
        decisionHistory.add(new ApprovalDecision(status, approver, comment, when));
        registerEvent(new DomainEvents.ApprovalRejected(approvalId, status, "tenant", "workspace", "project", when));
    }

    public void expire(UserId actor, Instant when) {
        assertPending();
        status = ApprovalStatus.EXPIRED;
        decisionHistory.add(new ApprovalDecision(status, actor, "expired", when));
    }

    public void escalate(UserId actor, Instant when) {
        assertPending();
        status = ApprovalStatus.ESCALATED;
        decisionHistory.add(new ApprovalDecision(status, actor, "escalated", when));
    }

    public ApprovalStatus status() {
        return status;
    }

    public List<ApprovalDecision> decisionHistory() {
        return List.copyOf(decisionHistory);
    }

    private void assertPending() {
        if (status != ApprovalStatus.PENDING) {
            throw new IllegalStateException("approval is not pending");
        }
    }
}
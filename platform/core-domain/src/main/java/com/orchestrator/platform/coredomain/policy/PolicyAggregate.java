package com.orchestrator.platform.coredomain.policy;

import com.orchestrator.platform.common.id.EntityId;
import com.orchestrator.platform.coredomain.event.DomainEvents;
import com.orchestrator.platform.coredomain.valueobject.Expression;
import com.orchestrator.platform.coredomain.valueobject.UserId;
import com.orchestrator.platform.domain.AggregateRoot;

import java.time.Instant;
import java.util.Set;

import static com.orchestrator.platform.coredomain.internal.DomainAssertions.requireNonBlank;

public final class PolicyAggregate extends AggregateRoot {

    private final String policyId;
    private final PolicyType policyType;
    private String name;
    private Expression ruleExpression;
    private Set<UserId> reviewers;

    public PolicyAggregate(String policyId,
                           PolicyType policyType,
                           String name,
                           Expression ruleExpression,
                           Set<UserId> reviewers,
                           Instant createdAt) {
        super(new EntityId(policyId), 0L, createdAt, "system");
        this.policyId = requireNonBlank(policyId, "policyId");
        this.policyType = policyType;
        this.name = requireNonBlank(name, "policyName");
        this.ruleExpression = ruleExpression;
        this.reviewers = Set.copyOf(reviewers);
        validate();
    }

    public void validate() {
        if (ruleExpression == null) {
            throw new IllegalStateException("policy must have an expression");
        }
        if (policyType == PolicyType.APPROVAL && reviewers.isEmpty()) {
            throw new IllegalStateException("approval policies must have reviewers");
        }
    }

    public void changeRule(Expression expression, Instant when) {
        this.ruleExpression = expression;
        validate();
        registerEvent(new DomainEvents.PolicyChanged(policyId, "tenant", "workspace", "project", when));
    }
}
package com.orchestrator.platform.coredomain.environment;

import com.orchestrator.platform.common.id.EntityId;
import com.orchestrator.platform.coredomain.valueobject.EnvironmentName;
import com.orchestrator.platform.domain.AggregateRoot;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

public final class EnvironmentAggregate extends AggregateRoot {

    private final String environmentId;
    private final EnvironmentName environmentName;
    private final Set<PromotionRule> promotionRules;

    public EnvironmentAggregate(String environmentId, EnvironmentName environmentName, Set<PromotionRule> promotionRules,
                                Instant createdAt) {
        super(new EntityId(environmentId), 0L, createdAt, "system");
        this.environmentId = environmentId;
        this.environmentName = environmentName;
        this.promotionRules = new HashSet<>(promotionRules);
    }

    public void validatePromotion(EnvironmentName target) {
        boolean exists = promotionRules.stream().anyMatch(rule -> rule.from() == environmentName && rule.to() == target);
        if (!exists) {
            throw new IllegalStateException("promotion not allowed from " + environmentName + " to " + target);
        }
    }
}
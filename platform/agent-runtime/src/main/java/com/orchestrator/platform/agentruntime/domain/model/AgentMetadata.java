package com.orchestrator.platform.agentruntime.domain.model;

import java.util.Map;
import java.util.Set;

public record AgentMetadata(
        String agentId,
        String name,
        String ownerTeam,
        String riskClassification,
        Set<String> domainTags,
        Map<String, String> labels
) {
}
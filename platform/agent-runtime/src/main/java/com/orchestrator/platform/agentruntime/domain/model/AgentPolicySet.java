package com.orchestrator.platform.agentruntime.domain.model;

import java.util.Set;

public record AgentPolicySet(Set<String> requiredPolicies, Set<String> optionalPolicies) {
}
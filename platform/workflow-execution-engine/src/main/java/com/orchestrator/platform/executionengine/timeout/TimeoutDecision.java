package com.orchestrator.platform.executionengine.timeout;

public record TimeoutDecision(TimeoutDecisionType decisionType, String reason) {
}
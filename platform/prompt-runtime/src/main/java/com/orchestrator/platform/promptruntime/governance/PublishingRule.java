package com.orchestrator.platform.promptruntime.governance;

public record PublishingRule(String ruleId, String description, boolean approvalRequired) {
}
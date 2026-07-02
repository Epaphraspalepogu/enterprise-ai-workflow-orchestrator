package com.orchestrator.platform.promptruntime.domain.model;

import java.time.Instant;

public record PromptExecution(String executionId, String promptId, PromptVersion version, Instant renderedAt, String renderedBy) {
}
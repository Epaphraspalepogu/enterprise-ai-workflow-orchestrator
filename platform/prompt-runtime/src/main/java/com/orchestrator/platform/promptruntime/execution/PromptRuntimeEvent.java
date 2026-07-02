package com.orchestrator.platform.promptruntime.execution;

import java.time.Instant;

public record PromptRuntimeEvent(String executionId, String nodeId, String eventName, Instant occurredAt) {
}
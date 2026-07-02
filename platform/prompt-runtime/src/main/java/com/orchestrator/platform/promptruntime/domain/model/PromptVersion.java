package com.orchestrator.platform.promptruntime.domain.model;

import com.orchestrator.platform.coredomain.valueobject.Version;

import java.time.Instant;

public record PromptVersion(Version version, PromptLifecycleState state, Instant createdAt, String createdBy, String changeSummary) {
}
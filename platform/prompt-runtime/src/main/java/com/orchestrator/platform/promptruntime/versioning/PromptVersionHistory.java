package com.orchestrator.platform.promptruntime.versioning;

import com.orchestrator.platform.promptruntime.domain.model.PromptVersion;

import java.util.List;

public record PromptVersionHistory(List<PromptVersion> versions) {
    public PromptVersionHistory {
        versions = versions == null ? List.of() : List.copyOf(versions);
    }
}
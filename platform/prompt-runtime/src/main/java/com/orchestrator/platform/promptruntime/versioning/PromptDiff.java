package com.orchestrator.platform.promptruntime.versioning;

import com.orchestrator.platform.coredomain.valueobject.Version;

import java.util.List;

public record PromptDiff(Version fromVersion, Version toVersion, List<String> changes) {
    public PromptDiff {
        changes = changes == null ? List.of() : List.copyOf(changes);
    }
}
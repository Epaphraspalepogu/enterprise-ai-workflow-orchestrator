package com.orchestrator.platform.promptruntime.versioning;

import com.orchestrator.platform.promptruntime.domain.model.PromptDefinition;

public interface VersionComparisonService {
    PromptDiff compare(PromptDefinition current, PromptDefinition target);
}
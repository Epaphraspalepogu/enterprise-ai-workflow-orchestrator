package com.orchestrator.platform.promptruntime.versioning;

import com.orchestrator.platform.promptruntime.domain.model.PromptDefinition;

public interface VersionMergeService {
    PromptDefinition merge(PromptDefinition base, PromptDefinition incoming);
}
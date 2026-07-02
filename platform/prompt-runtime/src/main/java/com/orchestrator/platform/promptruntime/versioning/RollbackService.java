package com.orchestrator.platform.promptruntime.versioning;

import com.orchestrator.platform.coredomain.valueobject.Version;
import com.orchestrator.platform.promptruntime.domain.model.PromptDefinition;

public interface RollbackService {
    PromptDefinition rollback(PromptDefinition definition, Version targetVersion);
}
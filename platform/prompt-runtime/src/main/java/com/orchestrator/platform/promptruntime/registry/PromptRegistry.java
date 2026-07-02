package com.orchestrator.platform.promptruntime.registry;

import com.orchestrator.platform.coredomain.valueobject.PromptReference;
import com.orchestrator.platform.promptruntime.domain.model.PromptDefinition;
import com.orchestrator.platform.promptruntime.versioning.PromptVersionHistory;

import java.util.List;

public interface PromptRegistry extends com.orchestrator.platform.registry.registry.prompt.PromptRegistry<PromptDefinition> {

    PromptVersionHistory history(String promptId);

    @Override
    PromptDefinition resolve(PromptReference reference);

    @Override
    List<PromptDefinition> listByCategory(String category);

    @Override
    default List<PromptDefinition> versions(String promptId) {
        return List.of();
    }
}
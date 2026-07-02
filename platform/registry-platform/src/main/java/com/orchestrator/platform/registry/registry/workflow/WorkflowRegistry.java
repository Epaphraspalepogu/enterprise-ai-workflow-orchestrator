package com.orchestrator.platform.registry.registry.workflow;

import com.orchestrator.platform.registry.domain.Registry;
import com.orchestrator.platform.registry.domain.RegistryEntry;
import com.orchestrator.platform.registry.domain.RegistryReference;

public interface WorkflowRegistry<T> extends Registry<T> {
    String exportDefinition(RegistryReference reference, String format);

    RegistryEntry<T> importDefinition(String payload, String format, String actorId);

    java.util.List<String> validate(RegistryReference reference);
}
package com.orchestrator.platform.registry.integration.workflow;

import com.orchestrator.platform.registry.domain.RegistryReference;

import java.util.Optional;

public interface WorkflowDefinitionAssetResolver {
    Optional<RegistryReference> resolveWorkflowTemplate(RegistryReference reference);
}
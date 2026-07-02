package com.orchestrator.platform.executionengine.interpreter;

import com.orchestrator.platform.coredomain.workflow.WorkflowNode;
import com.orchestrator.platform.registry.domain.RegistryReference;

import java.util.Optional;

public interface RegistryNodeAssetResolver {
    Optional<RegistryReference> resolve(WorkflowNode node);
}
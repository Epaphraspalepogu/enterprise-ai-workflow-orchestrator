package com.orchestrator.platform.registry.integration.execution;

import com.orchestrator.platform.coredomain.workflow.WorkflowNodeConfiguration;
import com.orchestrator.platform.registry.domain.RegistryReference;

import java.util.Optional;

public interface ExecutionEngineAssetResolver {
    Optional<RegistryReference> resolveForNode(WorkflowNodeConfiguration configuration);
}
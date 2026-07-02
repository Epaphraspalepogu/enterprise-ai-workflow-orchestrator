package com.orchestrator.platform.registry.integration.agent;

import com.orchestrator.platform.registry.domain.RegistryReference;

import java.util.List;
import java.util.Optional;

public interface AgentRuntimeAssetResolver {
    Optional<RegistryReference> resolveAgent(RegistryReference reference);

    Optional<RegistryReference> resolvePrompt(RegistryReference reference);

    List<RegistryReference> resolveTools(String capability, int limit);

    List<RegistryReference> resolveKnowledgeAssets(String query, int limit);
}
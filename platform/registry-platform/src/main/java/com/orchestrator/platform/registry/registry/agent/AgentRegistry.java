package com.orchestrator.platform.registry.registry.agent;

import com.orchestrator.platform.coredomain.valueobject.Version;
import com.orchestrator.platform.registry.dependencies.DependencyGraph;
import com.orchestrator.platform.registry.domain.Registry;
import com.orchestrator.platform.registry.domain.RegistryEntry;
import com.orchestrator.platform.registry.domain.RegistryReference;

import java.util.List;

public interface AgentRegistry extends Registry<AgentAsset> {
    RegistryEntry<AgentAsset> registerAgent(RegistryEntry<AgentAsset> entry);

    RegistryEntry<AgentAsset> updateAgent(RegistryEntry<AgentAsset> entry);

    RegistryEntry<AgentAsset> cloneAgent(RegistryReference source, String targetAssetId, String actorId);

    RegistryEntry<AgentAsset> forkAgent(RegistryReference source, String targetAssetId, String actorId);

    RegistryEntry<AgentAsset> publishAgent(RegistryReference reference, String actorId);

    RegistryEntry<AgentAsset> deprecateAgent(RegistryReference reference, String actorId, String reason);

    List<RegistryEntry<AgentAsset>> searchAgents(String query, int limit);

    com.orchestrator.platform.registry.versioning.VersionDiff compareVersions(String assetId, Version from, Version to);

    RegistryEntry<AgentAsset> rollbackAgent(String assetId, Version targetVersion, String actorId, String reason);

    DependencyGraph dependencyGraph(RegistryReference reference);

    List<String> discoverCapabilities(RegistryReference reference);
}
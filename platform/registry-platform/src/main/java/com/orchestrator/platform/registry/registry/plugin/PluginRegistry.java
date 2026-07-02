package com.orchestrator.platform.registry.registry.plugin;

import com.orchestrator.platform.registry.domain.Registry;
import com.orchestrator.platform.registry.domain.RegistryEntry;
import com.orchestrator.platform.registry.domain.RegistryReference;

import java.util.List;

public interface PluginRegistry<T> extends Registry<T> {
    RegistryEntry<T> install(RegistryReference reference, String targetRuntime, String actorId);

    RegistryEntry<T> uninstall(RegistryReference reference, String targetRuntime, String actorId);

    List<RegistryEntry<T>> discoverMarketplaceExtensions(String query, int limit);
}
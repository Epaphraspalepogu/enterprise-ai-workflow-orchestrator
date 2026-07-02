package com.orchestrator.platform.registry.registry.tool;

import com.orchestrator.platform.registry.domain.Registry;
import com.orchestrator.platform.registry.domain.RegistryEntry;
import com.orchestrator.platform.registry.domain.RegistryReference;

import java.util.List;

public interface ToolRegistry<T> extends Registry<T> {
    List<RegistryEntry<T>> discoverByCapability(String capability, int limit);

    boolean isProviderSupported(RegistryReference reference, String provider);

    boolean isCompatible(RegistryReference reference, String runtimeVersion);
}
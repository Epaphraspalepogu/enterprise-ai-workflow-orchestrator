package com.orchestrator.platform.registry.registry.model;

import com.orchestrator.platform.registry.domain.Registry;
import com.orchestrator.platform.registry.domain.RegistryEntry;

import java.util.List;

public interface ModelRegistry<T> extends Registry<T> {
    List<RegistryEntry<T>> findByCapability(String capability);

    List<RegistryEntry<T>> findByProvider(String provider);

    List<RegistryEntry<T>> findByAvailability(boolean available);
}
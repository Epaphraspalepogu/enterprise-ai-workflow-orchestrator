package com.orchestrator.platform.registry.registry.policy;

import com.orchestrator.platform.registry.domain.Registry;
import com.orchestrator.platform.registry.domain.RegistryEntry;

import java.util.List;

public interface PolicyRegistry<T> extends Registry<T> {
    List<RegistryEntry<T>> findByScope(PolicyScope scope);
}
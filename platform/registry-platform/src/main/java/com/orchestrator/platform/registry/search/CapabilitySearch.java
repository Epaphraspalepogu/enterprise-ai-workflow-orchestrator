package com.orchestrator.platform.registry.search;

import com.orchestrator.platform.registry.domain.RegistryReference;

import java.util.List;
import java.util.Set;

public interface CapabilitySearch {
    List<RegistryReference> searchByCapabilities(Set<String> capabilities, int limit);
}
package com.orchestrator.platform.registry.search;

import com.orchestrator.platform.registry.domain.RegistryReference;

import java.util.List;

public interface DependencySearch {
    List<RegistryReference> searchByDependency(RegistryReference dependency, int limit);
}
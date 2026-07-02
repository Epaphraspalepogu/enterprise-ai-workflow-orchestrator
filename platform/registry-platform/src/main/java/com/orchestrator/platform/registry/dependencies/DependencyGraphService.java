package com.orchestrator.platform.registry.dependencies;

import com.orchestrator.platform.registry.domain.RegistryReference;

import java.util.List;

public interface DependencyGraphService {
    DependencyGraph buildGraph(RegistryReference root);

    List<RegistryReference> findDependents(RegistryReference target);

    boolean hasCycles(RegistryReference root);
}
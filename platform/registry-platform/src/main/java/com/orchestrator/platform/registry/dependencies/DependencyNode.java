package com.orchestrator.platform.registry.dependencies;

import com.orchestrator.platform.registry.domain.RegistryReference;

import java.util.List;

public record DependencyNode(RegistryReference reference, List<DependencyNode> dependencies) {
    public DependencyNode {
        dependencies = dependencies == null ? List.of() : List.copyOf(dependencies);
    }
}
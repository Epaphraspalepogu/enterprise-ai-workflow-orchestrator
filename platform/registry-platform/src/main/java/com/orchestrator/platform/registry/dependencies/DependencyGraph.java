package com.orchestrator.platform.registry.dependencies;

import java.util.List;

public record DependencyGraph(List<DependencyNode> roots) {
    public DependencyGraph {
        roots = roots == null ? List.of() : List.copyOf(roots);
    }
}
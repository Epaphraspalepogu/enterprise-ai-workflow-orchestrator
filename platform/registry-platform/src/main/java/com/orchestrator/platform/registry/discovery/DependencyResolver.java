package com.orchestrator.platform.registry.discovery;

import com.orchestrator.platform.registry.domain.RegistryDependency;
import com.orchestrator.platform.registry.domain.RegistryReference;

import java.util.List;

public interface DependencyResolver {
    List<RegistryDependency> resolveDependencies(RegistryReference reference);
}
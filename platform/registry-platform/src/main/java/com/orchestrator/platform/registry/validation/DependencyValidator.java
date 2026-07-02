package com.orchestrator.platform.registry.validation;

import com.orchestrator.platform.registry.domain.RegistryDependency;

import java.util.List;

public interface DependencyValidator {
    List<String> validate(List<RegistryDependency> dependencies);
}
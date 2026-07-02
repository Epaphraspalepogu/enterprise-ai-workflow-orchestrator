package com.orchestrator.platform.registry.validation;

import com.orchestrator.platform.registry.domain.RegistryEntry;

import java.util.List;

public interface RegistryValidator<T> {
    List<String> validate(RegistryEntry<T> entry);
}
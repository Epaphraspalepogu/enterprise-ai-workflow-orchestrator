package com.orchestrator.platform.registry.search;

import com.orchestrator.platform.registry.domain.RegistryCategory;
import com.orchestrator.platform.registry.domain.RegistryReference;

import java.util.List;

public interface CategorySearch {
    List<RegistryReference> searchByCategory(RegistryCategory category, int limit);
}
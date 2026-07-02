package com.orchestrator.platform.registry.search;

import com.orchestrator.platform.registry.domain.RegistryCategory;
import com.orchestrator.platform.registry.domain.RegistryReference;

import java.util.List;

public interface SemanticSearch {
    List<RegistryReference> searchByMeaning(String query, List<RegistryCategory> categories, int limit);
}
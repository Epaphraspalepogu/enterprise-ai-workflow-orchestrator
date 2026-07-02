package com.orchestrator.platform.registry.search;

import com.orchestrator.platform.registry.domain.RegistryReference;

import java.util.List;
import java.util.Set;

public interface TagSearch {
    List<RegistryReference> searchByTags(Set<String> tags, int limit);
}
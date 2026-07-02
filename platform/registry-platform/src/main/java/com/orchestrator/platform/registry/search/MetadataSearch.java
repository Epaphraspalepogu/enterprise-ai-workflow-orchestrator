package com.orchestrator.platform.registry.search;

import com.orchestrator.platform.registry.domain.RegistryReference;

import java.util.List;
import java.util.Map;

public interface MetadataSearch {
    List<RegistryReference> searchByMetadata(Map<String, String> metadata, int limit);
}
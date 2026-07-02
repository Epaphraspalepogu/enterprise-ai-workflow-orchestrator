package com.orchestrator.platform.registry.domain;

import com.orchestrator.platform.coredomain.valueobject.Version;

import java.util.List;
import java.util.Optional;

public interface Registry<T> {
    RegistryEntry<T> register(RegistryEntry<T> entry);

    RegistryEntry<T> update(RegistryEntry<T> entry);

    RegistryEntry<T> publish(RegistryReference reference);

    RegistryEntry<T> deprecate(RegistryReference reference, String reason);

    RegistryEntry<T> archive(RegistryReference reference, String reason);

    void delete(RegistryReference reference);

    Optional<RegistryEntry<T>> resolve(RegistryReference reference);

    RegistrySearchResult<T> search(RegistrySearchRequest request);

    List<RegistryEntry<T>> versions(String assetId);

    RegistryEntry<T> rollback(String assetId, Version targetVersion, String reason);

    RegistrySnapshot<T> snapshot();

    RegistryStatistics statistics();
}
package com.orchestrator.platform.registry.domain;

import java.util.Set;

public record RegistryPermissions(
        Set<String> readers,
        Set<String> writers,
        Set<String> publishers,
        Set<String> approvers,
        Set<String> admins
) {
    public RegistryPermissions {
        readers = readers == null ? Set.of() : Set.copyOf(readers);
        writers = writers == null ? Set.of() : Set.copyOf(writers);
        publishers = publishers == null ? Set.of() : Set.copyOf(publishers);
        approvers = approvers == null ? Set.of() : Set.copyOf(approvers);
        admins = admins == null ? Set.of() : Set.copyOf(admins);
    }
}
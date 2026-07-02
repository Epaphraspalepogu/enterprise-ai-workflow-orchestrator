package com.orchestrator.platform.registry.domain;

public record RegistryOwner(String ownerId, String ownerType, String organizationId, String workspaceId) {
}
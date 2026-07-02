package com.orchestrator.platform.registry.domain;

public record RegistrySort(String field, Direction direction) {
    public enum Direction {
        ASC,
        DESC
    }
}
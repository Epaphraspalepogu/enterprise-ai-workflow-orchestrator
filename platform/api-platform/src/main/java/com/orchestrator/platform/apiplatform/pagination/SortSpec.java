package com.orchestrator.platform.apiplatform.pagination;

public record SortSpec(String field, Direction direction) {
    public enum Direction {
        ASC,
        DESC
    }
}
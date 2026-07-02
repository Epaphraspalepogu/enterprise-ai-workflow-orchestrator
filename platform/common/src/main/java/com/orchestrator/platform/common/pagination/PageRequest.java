package com.orchestrator.platform.common.pagination;

public record PageRequest(
        int pageSize,
        String pageToken,
        String sortBy,
        String sortOrder,
        String filter
) {

    public PageRequest {
        if (pageSize < 1 || pageSize > 1000) {
            throw new IllegalArgumentException("pageSize must be between 1 and 1000");
        }
    }

    public static PageRequest defaultRequest() {
        return new PageRequest(50, null, "createdAt", "desc", null);
    }
}
package com.orchestrator.platform.api;

import java.util.List;

public record PaginationResponse<T>(
        List<T> items,
        int pageSize,
        long totalEstimated,
        String nextPageToken
) {
}
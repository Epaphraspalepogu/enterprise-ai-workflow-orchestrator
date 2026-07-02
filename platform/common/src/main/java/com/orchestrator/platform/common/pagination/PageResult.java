package com.orchestrator.platform.common.pagination;

import java.util.List;

public record PageResult<T>(
        List<T> items,
        int pageSize,
        long totalEstimated,
        String nextPageToken
) {
}
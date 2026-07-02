package com.orchestrator.platform.api;

import com.orchestrator.platform.common.pagination.PageResult;
import org.springframework.http.ResponseEntity;

public final class ResponseFactory {

    private ResponseFactory() {
    }

    public static <T> ResponseEntity<StandardResponse<T>> ok(T data) {
        return ResponseEntity.ok(new StandardResponse<>(data));
    }

    public static <T> ResponseEntity<PaginationResponse<T>> paged(PageResult<T> pageResult) {
        return ResponseEntity.ok(new PaginationResponse<>(
                pageResult.items(),
                pageResult.pageSize(),
                pageResult.totalEstimated(),
                pageResult.nextPageToken()
        ));
    }
}
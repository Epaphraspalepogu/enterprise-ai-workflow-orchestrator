package com.orchestrator.platform.apiplatform.pagination;

public record CursorPageRequest(String cursor, int limit) {
}
package com.orchestrator.platform.toolruntime.message;

public record Pagination(int pageSize, String cursor, boolean hasNext) {
}
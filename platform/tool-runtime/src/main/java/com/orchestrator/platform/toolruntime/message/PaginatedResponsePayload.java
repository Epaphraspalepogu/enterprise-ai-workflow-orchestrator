package com.orchestrator.platform.toolruntime.message;

import java.util.List;
import java.util.Map;

public record PaginatedResponsePayload(List<Map<String, Object>> items, Pagination pagination) implements ResponsePayload {
    public PaginatedResponsePayload {
        items = items == null ? List.of() : List.copyOf(items);
    }

    @Override
    public PayloadType type() {
        return PayloadType.PAGINATED;
    }
}
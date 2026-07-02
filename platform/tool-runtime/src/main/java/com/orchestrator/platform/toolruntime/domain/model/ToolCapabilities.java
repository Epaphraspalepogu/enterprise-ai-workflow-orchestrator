package com.orchestrator.platform.toolruntime.domain.model;

import java.util.Set;

public record ToolCapabilities(
        Set<String> protocols,
        Set<String> operations,
        Set<String> contentTypes,
        boolean supportsStreaming,
        boolean supportsAsync,
        boolean supportsPagination,
        boolean supportsBinary
) {
}
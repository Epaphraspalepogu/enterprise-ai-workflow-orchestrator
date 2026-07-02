package com.orchestrator.platform.workflowdefinition.dto;

import com.orchestrator.platform.coredomain.valueobject.Version;

import java.util.List;

public record VersionComparisonDto(Version left, Version right, int leftNodeCount, int rightNodeCount,
                                   int leftEdgeCount, int rightEdgeCount, List<String> notes) {
}
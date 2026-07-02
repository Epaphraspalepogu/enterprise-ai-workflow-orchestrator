package com.orchestrator.platform.workflowdefinition.dto;

import java.util.List;

public record SearchResultsDto(List<WorkflowSummaryDto> items, int total) {
}
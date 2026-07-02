package com.orchestrator.platform.workflowdefinition.dto;

import java.util.List;

public record ValidationReportDto(boolean valid, List<ValidationIssue> issues) {
}
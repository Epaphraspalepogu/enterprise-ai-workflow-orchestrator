package com.orchestrator.platform.workflowdefinition.dto;

public record ValidationIssue(ValidationIssueType type, String code, String message, String path) {
}
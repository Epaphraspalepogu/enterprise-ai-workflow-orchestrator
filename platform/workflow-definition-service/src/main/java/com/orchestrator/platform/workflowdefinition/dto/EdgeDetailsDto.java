package com.orchestrator.platform.workflowdefinition.dto;

public record EdgeDetailsDto(String fromNodeId, String toNodeId, String label, int priority, String expression) {
}
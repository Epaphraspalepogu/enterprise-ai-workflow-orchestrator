package com.orchestrator.platform.workflowdefinition.dto;

public enum ValidationIssueType {
    MISSING_START_NODE,
    MISSING_END_NODE,
    DUPLICATE_IDS,
    DISCONNECTED_NODES,
    CYCLES,
    INVALID_EXPRESSIONS,
    BROKEN_REFERENCES,
    SCHEMA_VALIDATION,
    VARIABLE_VALIDATION,
    CONFIGURATION_VALIDATION
}
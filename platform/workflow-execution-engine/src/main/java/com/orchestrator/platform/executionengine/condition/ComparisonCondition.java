package com.orchestrator.platform.executionengine.condition;

public record ComparisonCondition(String variableName, ComparisonOperator operator, String expectedValue) implements Condition {
}
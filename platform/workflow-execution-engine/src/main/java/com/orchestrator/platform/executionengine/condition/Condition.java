package com.orchestrator.platform.executionengine.condition;

public sealed interface Condition permits BooleanCondition, VariableCondition, ComparisonCondition, ExpressionCondition {
}
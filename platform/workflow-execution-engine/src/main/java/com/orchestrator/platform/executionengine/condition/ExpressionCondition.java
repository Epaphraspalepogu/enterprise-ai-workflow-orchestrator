package com.orchestrator.platform.executionengine.condition;

import com.orchestrator.platform.coredomain.valueobject.Expression;

public record ExpressionCondition(Expression expression) implements Condition {
}
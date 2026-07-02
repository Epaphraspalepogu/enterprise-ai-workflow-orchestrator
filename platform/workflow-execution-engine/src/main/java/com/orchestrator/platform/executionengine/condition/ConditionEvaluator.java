package com.orchestrator.platform.executionengine.condition;

import com.orchestrator.platform.coredomain.valueobject.Expression;
import com.orchestrator.platform.executionengine.context.ExecutionContext;

public interface ConditionEvaluator {
    boolean evaluate(Expression expression, ExecutionContext context);
}
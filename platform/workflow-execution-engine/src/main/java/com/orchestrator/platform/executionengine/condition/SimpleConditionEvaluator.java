package com.orchestrator.platform.executionengine.condition;

import com.orchestrator.platform.coredomain.valueobject.Expression;
import com.orchestrator.platform.executionengine.context.ExecutionContext;

public final class SimpleConditionEvaluator implements ConditionEvaluator {
    @Override
    public boolean evaluate(Expression expression, ExecutionContext context) {
        String source = expression.value().trim();
        if ("true".equalsIgnoreCase(source)) {
            return true;
        }
        if ("false".equalsIgnoreCase(source)) {
            return false;
        }

        if (source.contains("==")) {
            String[] tokens = source.split("==", 2);
            String left = tokens[0].trim();
            String right = tokens[1].trim().replace("'", "").replace("\"", "");
            Object value = context.variables().get(left);
            return value != null && right.equals(String.valueOf(value));
        }

        if (source.contains("!=")) {
            String[] tokens = source.split("!=", 2);
            String left = tokens[0].trim();
            String right = tokens[1].trim().replace("'", "").replace("\"", "");
            Object value = context.variables().get(left);
            return value == null || !right.equals(String.valueOf(value));
        }

        throw new IllegalStateException("unsupported expression: " + source);
    }
}
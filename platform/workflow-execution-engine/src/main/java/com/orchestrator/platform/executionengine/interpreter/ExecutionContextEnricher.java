package com.orchestrator.platform.executionengine.interpreter;

import com.orchestrator.platform.executionengine.context.ExecutionContext;

public interface ExecutionContextEnricher {
    ExecutionContext enrich(ExecutionContext context);
}
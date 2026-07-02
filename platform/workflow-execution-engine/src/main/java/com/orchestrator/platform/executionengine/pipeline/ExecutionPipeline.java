package com.orchestrator.platform.executionengine.pipeline;

import com.orchestrator.platform.coredomain.workflow.WorkflowNode;
import com.orchestrator.platform.executionengine.context.ExecutionContext;
import com.orchestrator.platform.executionengine.interpreter.ExecutionContextEnricher;
import com.orchestrator.platform.executionengine.interpreter.NodeExecutionResult;
import com.orchestrator.platform.executionengine.interpreter.NodeExecutionValidator;

import java.util.List;

public final class ExecutionPipeline {

    private final List<NodeExecutionValidator> validators;
    private final List<ExecutionContextEnricher> enrichers;
    private final List<ExecutionInterceptor> interceptors;
    private final List<ExecutionMiddleware> middleware;
    private final List<ExecutionHook> hooks;

    public ExecutionPipeline(List<NodeExecutionValidator> validators,
                             List<ExecutionContextEnricher> enrichers,
                             List<ExecutionInterceptor> interceptors,
                             List<ExecutionMiddleware> middleware,
                             List<ExecutionHook> hooks) {
        this.validators = List.copyOf(validators);
        this.enrichers = List.copyOf(enrichers);
        this.interceptors = List.copyOf(interceptors);
        this.middleware = List.copyOf(middleware);
        this.hooks = List.copyOf(hooks);
    }

    public PipelineResult execute(WorkflowNode node, ExecutionContext context, ExecutionMiddleware.Next terminal) {
        try {
            for (NodeExecutionValidator validator : validators) {
                validator.validate(node, context);
            }

            ExecutionContext effectiveContext = context;
            for (ExecutionContextEnricher enricher : enrichers) {
                effectiveContext = enricher.enrich(effectiveContext);
            }

            for (ExecutionHook hook : hooks) {
                hook.beforeNode(node, effectiveContext);
            }
            for (ExecutionInterceptor interceptor : interceptors) {
                interceptor.before(node, effectiveContext);
            }

            NodeExecutionResult result = chain(0, terminal).proceed(node, effectiveContext);

            for (ExecutionInterceptor interceptor : interceptors) {
                interceptor.after(node, effectiveContext, result);
            }
            for (ExecutionHook hook : hooks) {
                hook.afterNode(node, effectiveContext, result);
            }
            return new PipelineResult(effectiveContext, result);
        } catch (RuntimeException ex) {
            for (ExecutionInterceptor interceptor : interceptors) {
                interceptor.onError(node, context, ex);
            }
            throw ex;
        }
    }

    private ExecutionMiddleware.Next chain(int index, ExecutionMiddleware.Next terminal) {
        if (index >= middleware.size()) {
            return terminal;
        }
        ExecutionMiddleware current = middleware.get(index);
        ExecutionMiddleware.Next next = chain(index + 1, terminal);
        return (node, context) -> current.invoke(node, context, next);
    }

    public record PipelineResult(ExecutionContext context, NodeExecutionResult result) {
    }
}
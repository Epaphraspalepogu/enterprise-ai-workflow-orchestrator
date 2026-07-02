package com.orchestrator.platform.executionengine.timeout;

public final class TimeoutManager {

    public TimeoutDecision evaluate(TimeoutPolicy policy, ExecutionTimeoutContext context) {
        if (context.nodeStartedAt().plus(policy.nodeTimeout()).isBefore(context.now())) {
            return new TimeoutDecision(TimeoutDecisionType.NODE_TIMED_OUT, "node timeout exceeded");
        }
        if (context.workflowStartedAt().plus(policy.executionTimeout()).isBefore(context.now())) {
            return new TimeoutDecision(TimeoutDecisionType.EXECUTION_TIMED_OUT, "execution timeout exceeded");
        }
        if (context.workflowStartedAt().plus(policy.globalTimeout()).isBefore(context.now())) {
            return new TimeoutDecision(TimeoutDecisionType.GLOBAL_TIMED_OUT, "global timeout exceeded");
        }
        return new TimeoutDecision(TimeoutDecisionType.CONTINUE, "within timeout window");
    }
}
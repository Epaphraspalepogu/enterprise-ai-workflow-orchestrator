package com.orchestrator.platform.promptruntime.lifecycle;

import com.orchestrator.platform.promptruntime.domain.model.PromptLifecycleOperation;
import com.orchestrator.platform.promptruntime.domain.model.PromptLifecycleState;

import java.util.Map;
import java.util.Set;

public final class PromptLifecycleValidator {

    private static final Map<PromptLifecycleState, Set<PromptLifecycleOperation>> ALLOWED = Map.of(
            PromptLifecycleState.DRAFT, Set.of(PromptLifecycleOperation.MOVE_TO_REVIEW, PromptLifecycleOperation.CLONE, PromptLifecycleOperation.FORK),
            PromptLifecycleState.REVIEW, Set.of(PromptLifecycleOperation.APPROVE, PromptLifecycleOperation.ROLLBACK, PromptLifecycleOperation.CLONE, PromptLifecycleOperation.FORK),
            PromptLifecycleState.APPROVED, Set.of(PromptLifecycleOperation.PUBLISH, PromptLifecycleOperation.ROLLBACK, PromptLifecycleOperation.CLONE, PromptLifecycleOperation.FORK),
            PromptLifecycleState.PUBLISHED, Set.of(PromptLifecycleOperation.DEPRECATE, PromptLifecycleOperation.ROLLBACK, PromptLifecycleOperation.CLONE, PromptLifecycleOperation.FORK),
            PromptLifecycleState.DEPRECATED, Set.of(PromptLifecycleOperation.ARCHIVE, PromptLifecycleOperation.ROLLBACK, PromptLifecycleOperation.CLONE, PromptLifecycleOperation.FORK),
            PromptLifecycleState.ARCHIVED, Set.of(PromptLifecycleOperation.CLONE, PromptLifecycleOperation.FORK)
    );

    public void validate(PromptLifecycleState state, PromptLifecycleOperation operation) {
        if (!ALLOWED.getOrDefault(state, Set.of()).contains(operation)) {
            throw new IllegalStateException("invalid prompt lifecycle operation: " + operation + " for state " + state);
        }
    }
}
package com.orchestrator.platform.promptruntime.domain.model;

public enum PromptLifecycleOperation {
    MOVE_TO_REVIEW,
    APPROVE,
    PUBLISH,
    DEPRECATE,
    ARCHIVE,
    ROLLBACK,
    CLONE,
    FORK
}
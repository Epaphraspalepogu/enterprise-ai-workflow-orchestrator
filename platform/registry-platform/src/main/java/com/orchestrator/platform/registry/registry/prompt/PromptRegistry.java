package com.orchestrator.platform.registry.registry.prompt;

import com.orchestrator.platform.coredomain.valueobject.PromptReference;

import java.util.List;

public interface PromptRegistry<T> {
    T resolve(PromptReference reference);

    List<T> listByCategory(String category);

    default List<T> versions(String promptId) {
        return List.of();
    }

    default List<T> listByLibrary(String libraryName) {
        return List.of();
    }

    default List<T> listPendingApprovals() {
        return List.of();
    }
}
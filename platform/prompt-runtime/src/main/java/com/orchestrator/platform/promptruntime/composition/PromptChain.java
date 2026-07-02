package com.orchestrator.platform.promptruntime.composition;

import java.util.List;

public record PromptChain(List<String> promptIds) {
    public PromptChain {
        promptIds = promptIds == null ? List.of() : List.copyOf(promptIds);
    }
}
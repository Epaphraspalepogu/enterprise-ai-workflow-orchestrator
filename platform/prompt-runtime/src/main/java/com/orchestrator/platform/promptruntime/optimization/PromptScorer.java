package com.orchestrator.platform.promptruntime.optimization;

public interface PromptScorer {
    double score(String renderedPrompt);
}
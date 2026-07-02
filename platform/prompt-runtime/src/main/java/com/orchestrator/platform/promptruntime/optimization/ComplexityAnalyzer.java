package com.orchestrator.platform.promptruntime.optimization;

public interface ComplexityAnalyzer {
    int score(String renderedPrompt);
}
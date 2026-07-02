package com.orchestrator.platform.agentruntime.prompt;

public interface PromptRenderer {
    String render(PromptTemplate template, PromptVariables variables);
}
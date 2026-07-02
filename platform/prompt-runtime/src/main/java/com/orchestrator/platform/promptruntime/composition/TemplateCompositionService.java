package com.orchestrator.platform.promptruntime.composition;

import com.orchestrator.platform.promptruntime.domain.model.PromptDefinition;

import java.util.List;

public interface TemplateCompositionService {
    String compose(PromptDefinition definition, List<PromptFragment> fragments);
}
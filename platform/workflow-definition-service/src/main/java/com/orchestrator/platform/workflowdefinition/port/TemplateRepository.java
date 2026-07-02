package com.orchestrator.platform.workflowdefinition.port;

import com.orchestrator.platform.workflowdefinition.dto.TemplateDto;

import java.util.Optional;

public interface TemplateRepository {
    TemplateDto save(TemplateDto templateDto);

    Optional<TemplateDto> findById(String templateId);
}
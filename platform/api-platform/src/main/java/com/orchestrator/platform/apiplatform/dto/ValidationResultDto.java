package com.orchestrator.platform.apiplatform.dto;

import java.util.List;

public record ValidationResultDto(boolean valid, List<String> errors, List<String> warnings) {
    public ValidationResultDto {
        errors = errors == null ? List.of() : List.copyOf(errors);
        warnings = warnings == null ? List.of() : List.copyOf(warnings);
    }
}
package com.orchestrator.platform.apiplatform.validation;

import java.util.List;

public interface BusinessValidator<T> {
    List<String> validateBusinessRules(T dto);
}
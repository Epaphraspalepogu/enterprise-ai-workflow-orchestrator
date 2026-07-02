package com.orchestrator.platform.apiplatform.validation;

import java.util.List;

public interface DtoValidator<T> {
    List<String> validate(T dto);
}
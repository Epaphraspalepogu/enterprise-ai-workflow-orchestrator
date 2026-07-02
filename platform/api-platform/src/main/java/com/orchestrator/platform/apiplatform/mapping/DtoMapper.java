package com.orchestrator.platform.apiplatform.mapping;

public interface DtoMapper<S, T> {
    T map(S source);
}
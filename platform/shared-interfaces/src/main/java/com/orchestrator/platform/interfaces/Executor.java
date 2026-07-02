package com.orchestrator.platform.interfaces;

public interface Executor<C, R> {
    R execute(C command);
}
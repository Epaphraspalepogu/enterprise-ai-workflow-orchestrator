package com.orchestrator.platform.interfaces;

public interface Factory<T, C> {
    T create(C context);
}
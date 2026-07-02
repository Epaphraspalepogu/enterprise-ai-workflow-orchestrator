package com.orchestrator.platform.interfaces;

public interface Plugin extends Configurable, LifecycleAware {
    String name();
}
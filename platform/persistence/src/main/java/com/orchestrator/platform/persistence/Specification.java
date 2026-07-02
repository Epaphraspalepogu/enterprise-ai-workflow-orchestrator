package com.orchestrator.platform.persistence;

@FunctionalInterface
public interface Specification<T> {
    boolean isSatisfiedBy(T candidate);
}
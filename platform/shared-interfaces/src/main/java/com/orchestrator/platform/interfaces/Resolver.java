package com.orchestrator.platform.interfaces;

public interface Resolver<K, V> {
    V resolve(K key);
}
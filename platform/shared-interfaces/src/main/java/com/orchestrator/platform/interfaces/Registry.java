package com.orchestrator.platform.interfaces;

import java.util.Optional;

public interface Registry<K, V> {
    Optional<V> find(K key);
}
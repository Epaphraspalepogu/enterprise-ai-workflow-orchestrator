package com.orchestrator.platform.testing;

import com.orchestrator.platform.interfaces.Repository;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public final class InMemoryRepositoryDouble<T, ID> implements Repository<T, ID> {

    private final Map<ID, T> store = new ConcurrentHashMap<>();
    private final IdExtractor<T, ID> idExtractor;

    public InMemoryRepositoryDouble(IdExtractor<T, ID> idExtractor) {
        this.idExtractor = idExtractor;
    }

    @Override
    public Optional<T> findById(ID id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public T save(T aggregate) {
        store.put(idExtractor.extract(aggregate), aggregate);
        return aggregate;
    }

    @FunctionalInterface
    public interface IdExtractor<T, ID> {
        ID extract(T aggregate);
    }
}
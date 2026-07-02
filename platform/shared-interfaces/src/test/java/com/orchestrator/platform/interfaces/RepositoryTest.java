package com.orchestrator.platform.interfaces;

import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertTrue;

class RepositoryTest {

    @Test
    void repositoryContractShouldBeImplementable() {
        Repository<String, String> repository = new Repository<>() {
            @Override
            public Optional<String> findById(String id) {
                return Optional.of(id);
            }

            @Override
            public String save(String aggregate) {
                return aggregate;
            }
        };

        assertTrue(repository.findById("id").isPresent());
    }
}
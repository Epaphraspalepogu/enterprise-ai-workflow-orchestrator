package com.orchestrator.platform.testing.fixtures;

import com.orchestrator.platform.common.pagination.PageResult;

import java.util.List;

public final class FixtureFactory {

    private FixtureFactory() {
    }

    public static PageResult<String> samplePagedResult() {
        return new PageResult<>(List.of("item-1", "item-2"), 2, 2, null);
    }
}
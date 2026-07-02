package com.orchestrator.platform.apiplatform.pagination;

import org.junit.jupiter.api.Test;

import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PaginationFilteringContractsTest {

    @Test
    void shouldSupportPaginationFilteringSortingAndProjection() {
        OffsetPageRequest offset = new OffsetPageRequest(20, 10);
        CursorPageRequest cursor = new CursorPageRequest("cursor-1", 25);
        FilterSpec filter = new FilterSpec(Map.of("status", "ACTIVE"), Set.of("critical"), "search-term");
        SortSpec sort = new SortSpec("updatedAt", SortSpec.Direction.DESC);
        ProjectionSpec projection = new ProjectionSpec(Set.of("id", "name", "status"), Set.of("versions"));

        assertEquals(20, offset.offset());
        assertEquals("cursor-1", cursor.cursor());
        assertEquals("ACTIVE", filter.equals().get("status"));
        assertEquals(SortSpec.Direction.DESC, sort.direction());
        assertTrue(projection.expand().contains("versions"));
    }
}
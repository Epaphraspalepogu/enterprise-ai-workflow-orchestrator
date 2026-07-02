package com.orchestrator.platform.workflowdefinition.port;

import com.orchestrator.platform.workflowdefinition.dto.SearchResultsDto;
import com.orchestrator.platform.workflowdefinition.query.SearchWorkflowsQuery;

public interface SearchRepository {
    SearchResultsDto search(SearchWorkflowsQuery query);
}
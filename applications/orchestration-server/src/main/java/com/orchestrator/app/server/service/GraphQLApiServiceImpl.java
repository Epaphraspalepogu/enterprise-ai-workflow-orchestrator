package com.orchestrator.app.server.service;

import com.orchestrator.platform.apiplatform.graphql.GraphQLMutation;
import com.orchestrator.platform.apiplatform.graphql.GraphQLQuery;
import com.orchestrator.platform.apiplatform.graphql.GraphQLSubscription;
import com.orchestrator.platform.apiplatform.service.GraphQLApiService;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class GraphQLApiServiceImpl implements GraphQLApiService {

    @Override
    public Map<String, Object> query(GraphQLQuery query) {
        return Map.of("data", Map.of("query", query.query(), "status", "ok"));
    }

    @Override
    public Map<String, Object> mutation(GraphQLMutation mutation) {
        return Map.of("data", Map.of("mutation", mutation.mutation(), "status", "ok"));
    }

    @Override
    public String subscription(GraphQLSubscription subscription) {
        return "sub-" + subscription.subscription().hashCode();
    }
}

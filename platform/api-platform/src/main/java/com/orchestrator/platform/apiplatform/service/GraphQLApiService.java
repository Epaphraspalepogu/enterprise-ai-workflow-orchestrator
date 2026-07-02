package com.orchestrator.platform.apiplatform.service;

import com.orchestrator.platform.apiplatform.graphql.GraphQLMutation;
import com.orchestrator.platform.apiplatform.graphql.GraphQLQuery;
import com.orchestrator.platform.apiplatform.graphql.GraphQLSubscription;

import java.util.Map;

public interface GraphQLApiService {
    Map<String, Object> query(GraphQLQuery query);

    Map<String, Object> mutation(GraphQLMutation mutation);

    String subscription(GraphQLSubscription subscription);
}
package com.orchestrator.platform.apiplatform.controller;

import com.orchestrator.platform.api.StandardResponse;
import com.orchestrator.platform.apiplatform.graphql.GraphQLMutation;
import com.orchestrator.platform.apiplatform.graphql.GraphQLQuery;
import com.orchestrator.platform.apiplatform.graphql.GraphQLSubscription;
import com.orchestrator.platform.apiplatform.service.GraphQLApiService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/graphql")
public class GraphQLController {

    private final GraphQLApiService graphQLApiService;

    public GraphQLController(GraphQLApiService graphQLApiService) {
        this.graphQLApiService = graphQLApiService;
    }

    @PostMapping("/query")
    public StandardResponse<Map<String, Object>> query(@RequestBody GraphQLQuery query) {
        return new StandardResponse<>(graphQLApiService.query(query));
    }

    @PostMapping("/mutation")
    public StandardResponse<Map<String, Object>> mutation(@RequestBody GraphQLMutation mutation) {
        return new StandardResponse<>(graphQLApiService.mutation(mutation));
    }

    @PostMapping("/subscription")
    public StandardResponse<String> subscription(@RequestBody GraphQLSubscription subscription) {
        return new StandardResponse<>(graphQLApiService.subscription(subscription));
    }
}
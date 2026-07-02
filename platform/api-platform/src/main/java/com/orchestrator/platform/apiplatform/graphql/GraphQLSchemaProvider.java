package com.orchestrator.platform.apiplatform.graphql;

public interface GraphQLSchemaProvider {
    String workflowSchema();

    String executionSchema();

    String registrySchema();

    String knowledgeSchema();

    String promptSchema();
}
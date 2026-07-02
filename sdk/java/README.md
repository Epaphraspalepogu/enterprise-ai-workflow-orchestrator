# Java SDK Example

## Use Case
Submit a workflow execution request and poll status.

## Example
```java
WorkflowClient client = WorkflowClient.builder().baseUrl(baseUrl).token(token).build();
ExecutionResponse created = client.executions().start("invoice-processing-v1", payload);
ExecutionResponse status = client.executions().get(created.executionId());
```

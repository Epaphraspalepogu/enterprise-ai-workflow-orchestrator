# Go SDK Example

## Use Case
Schedule recurring workflow execution.

## Example
```go
client := sdk.NewWorkflowClient(baseURL, token)
created, _ := client.Executions.Start(ctx, "invoice-processing-v1", payload)
status, _ := client.Executions.Get(ctx, created.ExecutionID)
fmt.Println(status.State)
```

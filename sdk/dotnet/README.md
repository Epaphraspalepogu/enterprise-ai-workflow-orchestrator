# .NET SDK Example

## Use Case
Run document approval workflow and fetch results.

## Example
```csharp
var client = new WorkflowClient(baseUrl, token);
var created = await client.Executions.StartAsync("document-approval-v1", payload);
var status = await client.Executions.GetAsync(created.ExecutionId);
Console.WriteLine(status.State);
```

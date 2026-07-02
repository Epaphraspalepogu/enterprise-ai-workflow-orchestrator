# TypeScript SDK Example

## Use Case
Trigger code-review-assistant workflow from CI event.

## Example
```ts
const client = new WorkflowClient({ baseUrl, token });
const created = await client.executions.start("code-review-assistant-v1", payload);
const status = await client.executions.get(created.executionId);
console.log(status.state);
```

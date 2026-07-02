# Python SDK Example

## Use Case
Run a knowledge-assisted workflow.

## Example
```python
client = WorkflowClient(base_url=base_url, token=token)
created = client.executions.start(workflow_id="knowledge-assistant-v1", payload=payload)
status = client.executions.get(created["executionId"])
print(status["state"])
```

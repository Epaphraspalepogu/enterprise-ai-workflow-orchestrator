# API Design

## 1. Purpose
Define the versioned REST API surface for platform consumers, UI clients, and system integrations.

## 2. API Design Principles
- Resource-oriented endpoints
- Strict versioning at path level
- Idempotent create and command operations where required
- Consistent pagination, filtering, sorting
- Standardized error model
- Tenant-aware authorization checks on every request

## 3. Base Conventions
- Base path: /api/v1
- Content type: application/json
- Auth: OAuth2 bearer token with tenant and role claims
- Request id header: X-Request-Id
- Idempotency header: Idempotency-Key for command endpoints

## 4. Authentication and Authorization
- Authentication via enterprise SSO token validation
- Authorization via RBAC plus policy checks
- Forbidden responses must include policy reference and remediation guidance where allowed

## 5. Endpoint Groups

### 5.1 Workflow APIs
| Method | Endpoint | Description |
|---|---|---|
| POST | /workflows | Create workflow draft |
| GET | /workflows | List workflows |
| GET | /workflows/{workflowId} | Get workflow details |
| PATCH | /workflows/{workflowId} | Update workflow draft metadata |
| POST | /workflows/{workflowId}/versions | Create new version from draft |
| POST | /workflows/{workflowId}/versions/{versionId}/validate | Run validation |
| POST | /workflows/{workflowId}/versions/{versionId}/publish | Publish version |
| POST | /workflows/{workflowId}/versions/{versionId}/promote | Promote to environment |
| POST | /workflows/{workflowId}/versions/{versionId}/deprecate | Deprecate version |

Sample request for create workflow:
```json
{
  "name": "customer-support-intake",
  "description": "Classify and route inbound support requests",
  "projectId": "proj_123",
  "tags": ["support", "triage"]
}
```

Sample response:
```json
{
  "workflowId": "wf_8f2a",
  "status": "draft",
  "createdAt": "2026-07-02T12:00:00Z"
}
```

### 5.2 Execution APIs
| Method | Endpoint | Description |
|---|---|---|
| POST | /executions | Start execution |
| GET | /executions | List executions |
| GET | /executions/{executionId} | Get execution detail |
| POST | /executions/{executionId}/pause | Pause execution |
| POST | /executions/{executionId}/resume | Resume execution |
| POST | /executions/{executionId}/cancel | Cancel execution |
| POST | /executions/{executionId}/replay | Replay execution for analysis |

Start execution request:
```json
{
  "workflowVersionId": "wfv_12",
  "input": {
    "ticketId": "TCK-1001",
    "message": "Customer cannot login"
  },
  "triggerContext": {
    "source": "api"
  }
}
```

Start execution response:
```json
{
  "executionId": "exe_901",
  "status": "queued",
  "acceptedAt": "2026-07-02T12:01:00Z"
}
```

### 5.3 Approval APIs
| Method | Endpoint | Description |
|---|---|---|
| GET | /approvals | List pending and historical approvals |
| GET | /approvals/{approvalId} | Get approval details |
| POST | /approvals/{approvalId}/approve | Approve request |
| POST | /approvals/{approvalId}/reject | Reject request |
| POST | /approvals/{approvalId}/escalate | Escalate request |

Decision request sample:
```json
{
  "reasonCode": "VALIDATED_POLICY_COMPLIANT",
  "comment": "Approved after reviewing generated response"
}
```

### 5.4 Registry APIs
| Method | Endpoint | Description |
|---|---|---|
| POST | /registry/agents | Register agent |
| POST | /registry/tools | Register tool |
| POST | /registry/prompts | Register prompt |
| GET | /registry/components | Search components |
| POST | /registry/components/{componentId}/approve | Approve component version |
| POST | /registry/components/{componentId}/deprecate | Deprecate component version |

### 5.5 Policy APIs
| Method | Endpoint | Description |
|---|---|---|
| POST | /policies | Create policy |
| GET | /policies | List policies |
| POST | /policies/{policyId}/simulate | Simulate policy decision |
| POST | /policies/evaluate | Evaluate policy context |

### 5.6 Admin APIs
| Method | Endpoint | Description |
|---|---|---|
| POST | /workspaces | Create workspace |
| POST | /projects | Create project |
| POST | /environments | Create environment |
| POST | /rbac/roles | Create role |
| POST | /rbac/bindings | Assign role binding |

### 5.7 Analytics APIs
| Method | Endpoint | Description |
|---|---|---|
| GET | /analytics/costs | Cost and token usage metrics |
| GET | /analytics/executions | Execution reliability metrics |
| GET | /analytics/outcomes | Outcome KPI trends |

## 6. Pagination, Filtering, Sorting
Query parameters:
- pageSize
- pageToken
- sortBy
- sortOrder
- filter expressions by status, owner, time ranges, tags

Response envelope:
```json
{
  "items": [],
  "nextPageToken": "token_abc",
  "totalEstimated": 1200
}
```

## 7. Standard Error Model
```json
{
  "error": {
    "code": "POLICY_DENIED",
    "message": "Action blocked by deployment policy",
    "details": {
      "policyId": "pol_342",
      "checkpoint": "promotion"
    },
    "requestId": "req_5f1"
  }
}
```

Error classes:
- validation_error
- authentication_error
- authorization_error
- policy_denied
- not_found
- conflict
- rate_limited
- dependency_failure
- internal_error

## 8. API Versioning Strategy
- URI major versioning, for example /api/v1
- Non-breaking additions allowed within major version
- Breaking changes only in new major version
- Deprecation notices provided via response headers and lifecycle API

## 9. Rate Limiting and Quotas
- Tenant-level and token-level rate limits
- Specialized limits for high-cost operations such as execution start bursts
- Quota breach response returns 429 with retry guidance

## 10. Webhook and Callback Security
- HMAC signature validation for inbound webhooks
- Replay protection via nonce and timestamp checks
- Optional IP allowlists for enterprise deployments

## 11. Long-Running Operation Pattern
Some operations are asynchronous and must expose operation resources:
- workflow validation
- workflow promotion
- execution replay generation

Pattern:
- POST action returns 202 Accepted with operationId
- GET /operations/{operationId} returns status, progress, and terminal outcome

Operation status values:
- pending
- running
- succeeded
- failed
- cancelled

## 12. Optimistic Concurrency and Idempotency Semantics
- Mutable resources support ETag and If-Match headers
- Update requests without concurrency token are rejected for protected resources
- Idempotency-Key is mandatory for execution start and command APIs that can create side effects

Conflict behavior:
- Return 409 for conflicting state transitions
- Return 412 for failed precondition due to stale concurrency token

## 13. Query Safety and Cardinality Controls
- Maximum pageSize enforced per endpoint class
- Filterable fields are explicitly allowlisted
- Unbounded wildcard filtering is blocked on high-cardinality resources

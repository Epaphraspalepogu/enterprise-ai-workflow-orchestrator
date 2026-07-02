import { createApiClients } from "@/api/adapters";
import type { HttpClient } from "@/api/httpClient";

describe("api integration adapters", () => {
  it("maps workflow list through interface adapter", async () => {
    const http: HttpClient = {
      get: async () => ({ items: [{ workflowId: "wf-1", name: "A", owner: "o", status: "PUBLISHED", version: "v1", tags: [] }], totalEstimated: 1 }),
      post: async () => ({}),
      patch: async () => ({}),
      delete: async () => {}
    };

    const api = createApiClients(http);
    const result = await api.workflow.list();
    expect(result.items[0].workflowId).toBe("wf-1");
  });
});

import http from "k6/http";
import { check } from "k6";

export const options = {
  scenarios: {
    execute_workflows: {
      executor: "constant-arrival-rate",
      rate: 20,
      timeUnit: "1s",
      duration: "5m",
      preAllocatedVUs: 50,
      maxVUs: 120
    }
  }
};

export default function () {
  const payload = JSON.stringify({ workflowId: "invoice-processing-v1", input: { invoiceId: "INV-100" } });
  const res = http.post(`${__ENV.BASE_URL}/api/v1/executions`, payload, {
    headers: { "Content-Type": "application/json" }
  });
  check(res, { "accepted": (r) => r.status === 202 || r.status === 200 });
}

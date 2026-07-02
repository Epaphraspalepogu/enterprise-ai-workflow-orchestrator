import http from "k6/http";
import { check, sleep } from "k6";

export const options = {
  vus: 30,
  duration: "3m",
  thresholds: {
    http_req_duration: ["p(95)<350"],
    http_req_failed: ["rate<0.01"]
  }
};

export default function () {
  const res = http.get(`${__ENV.BASE_URL}/api/v1/health`);
  check(res, { "status 200": (r) => r.status === 200 });
  sleep(0.5);
}

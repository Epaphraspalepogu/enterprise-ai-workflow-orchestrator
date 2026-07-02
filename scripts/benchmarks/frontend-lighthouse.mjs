import { execSync } from "node:child_process";

const target = process.env.FRONTEND_URL || "http://localhost:4173";
const cmd = `npx lighthouse ${target} --quiet --chrome-flags=\"--headless\" --output=json --output-path=./scripts/benchmarks/lighthouse-report.json`;

try {
  execSync(cmd, { stdio: "inherit" });
  console.log("Lighthouse benchmark completed");
} catch (err) {
  console.error("Lighthouse benchmark failed", err.message);
  process.exit(1);
}

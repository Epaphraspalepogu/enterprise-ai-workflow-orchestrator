import { useEffect } from "react";
import { telemetry } from "@/services/telemetry";

export function usePerformanceTrace(metricName: string) {
  useEffect(() => {
    const start = performance.now();
    return () => {
      telemetry.trackPerformance(metricName, performance.now() - start);
    };
  }, [metricName]);
}

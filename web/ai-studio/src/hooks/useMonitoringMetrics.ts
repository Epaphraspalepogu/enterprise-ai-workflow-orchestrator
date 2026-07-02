import { useQuery } from "@tanstack/react-query";
import { apiService } from "@/services/apiService";

export function useMonitoringMetrics() {
  return useQuery({
    queryKey: ["monitoring-metrics"],
    queryFn: () => apiService.monitoring.metrics()
  });
}

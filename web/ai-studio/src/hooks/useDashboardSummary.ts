import { useQuery } from "@tanstack/react-query";
import { apiService } from "@/services/apiService";

export function useDashboardSummary() {
  return useQuery({
    queryKey: ["dashboard-summary"],
    queryFn: () => apiService.dashboard.summary()
  });
}

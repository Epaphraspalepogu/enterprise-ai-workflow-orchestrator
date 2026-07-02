import { useQuery } from "@tanstack/react-query";
import { apiService } from "@/services/apiService";

export function useWorkflowList() {
  return useQuery({
    queryKey: ["workflows"],
    queryFn: () => apiService.workflow.list()
  });
}

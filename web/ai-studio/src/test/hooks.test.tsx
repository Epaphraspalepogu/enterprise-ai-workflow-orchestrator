import { QueryClient, QueryClientProvider } from "@tanstack/react-query";
import { renderHook, waitFor } from "@testing-library/react";
import { useWorkflowList } from "@/hooks/useWorkflowList";
import { vi } from "vitest";
import type { ReactNode } from "react";

vi.mock("@/services/apiService", () => ({
  apiService: {
    workflow: {
      list: vi.fn().mockResolvedValue({ items: [], totalEstimated: 0 })
    }
  }
}));

describe("hooks", () => {
  it("loads workflow list", async () => {
    const wrapper = ({ children }: { children: ReactNode }) => (
      <QueryClientProvider client={new QueryClient({ defaultOptions: { queries: { retry: false } } })}>{children}</QueryClientProvider>
    );

    const { result } = renderHook(() => useWorkflowList(), { wrapper });

    await waitFor(() => expect(result.current.isSuccess).toBe(true));
    expect(result.current.data?.items).toHaveLength(0);
  });
});

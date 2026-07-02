import DashboardPage from "@/pages/DashboardPage";
import { renderWithProviders } from "@/test/test-utils";
import { axe } from "jest-axe";
import { vi } from "vitest";

vi.mock("@/hooks/useDashboardSummary", () => ({
  useDashboardSummary: () => ({
    isPending: false,
    error: null,
    data: {
      runningExecutions: 12,
      workflowCount: 82,
      failureRate: 1.2,
      tokenUsage: 942000,
      estimatedCost: 232.14
    }
  })
}));

describe("accessibility", () => {
  it("dashboard has no obvious a11y violations", async () => {
    const { container } = renderWithProviders(<DashboardPage />);
    const results = await axe(container);
    expect(results).toHaveNoViolations();
  });
});

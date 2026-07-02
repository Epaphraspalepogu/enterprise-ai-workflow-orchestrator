import DashboardPage from "@/pages/DashboardPage";
import { renderWithProviders } from "@/test/test-utils";
import { screen } from "@testing-library/react";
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

describe("DashboardPage", () => {
  it("renders platform overview", () => {
    renderWithProviders(<DashboardPage />);
    expect(screen.getByText("Platform Overview")).toBeInTheDocument();
    expect(screen.getByText("Running Executions")).toBeInTheDocument();
  });
});

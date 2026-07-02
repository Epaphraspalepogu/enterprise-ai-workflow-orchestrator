import { RouterProvider, createMemoryRouter } from "react-router-dom";
import { render, screen } from "@testing-library/react";
import DashboardPage from "@/pages/DashboardPage";
import { vi } from "vitest";

vi.mock("@/hooks/useDashboardSummary", () => ({
  useDashboardSummary: () => ({ isPending: false, error: null, data: { runningExecutions: 1, workflowCount: 1, failureRate: 0, tokenUsage: 1, estimatedCost: 1 } })
}));

describe("routing", () => {
  it("renders dashboard route", async () => {
    const router = createMemoryRouter([{ path: "/dashboard", element: <DashboardPage /> }], { initialEntries: ["/dashboard"] });
    render(<RouterProvider router={router} />);
    expect(await screen.findByText("Platform Overview")).toBeInTheDocument();
  });
});

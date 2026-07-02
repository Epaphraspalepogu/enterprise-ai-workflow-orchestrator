import { ReactNode } from "react";
import { QueryClient, QueryClientProvider } from "@tanstack/react-query";
import { ThemeProvider } from "@mui/material/styles";
import { MemoryRouter } from "react-router-dom";
import { createStudioTheme } from "@/themes/studioTheme";
import { render } from "@testing-library/react";

export function renderWithProviders(node: ReactNode, route = "/dashboard") {
  const client = new QueryClient({ defaultOptions: { queries: { retry: false } } });
  return render(
    <MemoryRouter initialEntries={[route]}>
      <QueryClientProvider client={client}>
        <ThemeProvider theme={createStudioTheme("light")}>{node}</ThemeProvider>
      </QueryClientProvider>
    </MemoryRouter>
  );
}

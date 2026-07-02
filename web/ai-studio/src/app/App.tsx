import { QueryClientProvider } from "@tanstack/react-query";
import { ThemeProvider } from "@mui/material/styles";
import { CssBaseline } from "@mui/material";
import { RouterProvider } from "react-router-dom";
import { queryClient } from "@/app/queryClient";
import { router } from "@/app/router";
import { useThemeStore } from "@/stores/themeStore";
import { createStudioTheme } from "@/themes/studioTheme";

export function App() {
  const mode = useThemeStore((state) => state.mode);

  return (
    <QueryClientProvider client={queryClient}>
      <ThemeProvider theme={createStudioTheme(mode)}>
        <CssBaseline />
        <RouterProvider router={router} />
      </ThemeProvider>
    </QueryClientProvider>
  );
}

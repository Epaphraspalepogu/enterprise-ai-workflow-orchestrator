import { Box, Container, Stack, Toolbar } from "@mui/material";
import { Outlet } from "react-router-dom";
import { SideNavigation } from "@/shared/components/SideNavigation";
import { TopNavigation } from "@/shared/components/TopNavigation";
import { AppBreadcrumbs } from "@/shared/components/AppBreadcrumbs";
import { CommandPalette } from "@/shared/components/CommandPalette";

export function AppLayout() {
  return (
    <Stack direction="row" sx={{ minHeight: "100vh" }}>
      <SideNavigation />
      <Box sx={{ flexGrow: 1 }}>
        <TopNavigation />
        <Toolbar />
        <Container maxWidth="xl" sx={{ pb: 6 }}>
          <Stack spacing={2}>
            <AppBreadcrumbs />
            <Outlet />
          </Stack>
        </Container>
      </Box>
      <CommandPalette />
    </Stack>
  );
}

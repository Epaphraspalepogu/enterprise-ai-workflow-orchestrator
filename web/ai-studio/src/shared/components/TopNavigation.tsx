import { AppBar, Box, IconButton, MenuItem, Select, Stack, Toolbar, Typography } from "@mui/material";
import DarkModeIcon from "@mui/icons-material/DarkMode";
import LightModeIcon from "@mui/icons-material/LightMode";
import SearchIcon from "@mui/icons-material/Search";
import { useThemeStore } from "@/stores/themeStore";
import { useUiStore } from "@/stores/uiStore";
import { NotificationCenter } from "@/shared/components/NotificationCenter";

export function TopNavigation() {
  const mode = useThemeStore((state) => state.mode);
  const toggleTheme = useThemeStore((state) => state.toggleMode);
  const toggleCommand = useUiStore((state) => state.toggleCommandPalette);

  return (
    <AppBar position="sticky" color="transparent" elevation={0} sx={{ borderBottom: "1px solid", borderColor: "divider" }}>
      <Toolbar>
        <Typography variant="h6" sx={{ fontWeight: 700 }}>AI Studio</Typography>
        <Box sx={{ flexGrow: 1 }} />
        <Stack direction="row" spacing={1} alignItems="center">
          <Select size="small" defaultValue="prod">
            <MenuItem value="dev">Dev</MenuItem>
            <MenuItem value="stage">Stage</MenuItem>
            <MenuItem value="prod">Prod</MenuItem>
          </Select>
          <IconButton color="inherit" onClick={toggleCommand}><SearchIcon /></IconButton>
          <NotificationCenter />
          <IconButton color="inherit" onClick={toggleTheme}>
            {mode === "light" ? <DarkModeIcon /> : <LightModeIcon />}
          </IconButton>
        </Stack>
      </Toolbar>
    </AppBar>
  );
}

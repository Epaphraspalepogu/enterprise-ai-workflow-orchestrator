import DashboardIcon from "@mui/icons-material/Dashboard";
import AccountTreeIcon from "@mui/icons-material/AccountTree";
import PlayCircleOutlineIcon from "@mui/icons-material/PlayCircleOutline";
import AutoFixHighIcon from "@mui/icons-material/AutoFixHigh";
import PsychologyIcon from "@mui/icons-material/Psychology";
import BuildCircleIcon from "@mui/icons-material/BuildCircle";
import MenuBookIcon from "@mui/icons-material/MenuBook";
import Inventory2Icon from "@mui/icons-material/Inventory2";
import ModelTrainingIcon from "@mui/icons-material/ModelTraining";
import ScheduleIcon from "@mui/icons-material/Schedule";
import MonitorHeartIcon from "@mui/icons-material/MonitorHeart";
import AdminPanelSettingsIcon from "@mui/icons-material/AdminPanelSettings";
import SettingsIcon from "@mui/icons-material/Settings";
import PersonIcon from "@mui/icons-material/Person";
import { Box, Drawer, List, ListItemButton, ListItemIcon, ListItemText, Toolbar } from "@mui/material";
import { NavLink } from "react-router-dom";
import type { NavItem } from "@/shared/types/navigation";

const drawerWidth = 250;

const navItems: NavItem[] = [
  { label: "Dashboard", path: "/dashboard", icon: DashboardIcon },
  { label: "Workflow Designer", path: "/workflows/designer", icon: AccountTreeIcon },
  { label: "Workflow Explorer", path: "/workflows/explorer", icon: AccountTreeIcon },
  { label: "Execution Dashboard", path: "/executions", icon: PlayCircleOutlineIcon },
  { label: "Prompt Studio", path: "/prompts", icon: AutoFixHighIcon },
  { label: "Agent Studio", path: "/agents", icon: PsychologyIcon },
  { label: "Tool Explorer", path: "/tools", icon: BuildCircleIcon },
  { label: "Knowledge Explorer", path: "/knowledge", icon: MenuBookIcon },
  { label: "Registry Explorer", path: "/registry", icon: Inventory2Icon },
  { label: "Model Explorer", path: "/models", icon: ModelTrainingIcon },
  { label: "Scheduler", path: "/scheduler", icon: ScheduleIcon },
  { label: "Monitoring", path: "/monitoring", icon: MonitorHeartIcon },
  { label: "Administration", path: "/admin", icon: AdminPanelSettingsIcon },
  { label: "Settings", path: "/settings", icon: SettingsIcon },
  { label: "Profile", path: "/profile", icon: PersonIcon }
];

export function SideNavigation() {
  return (
    <Drawer
      variant="permanent"
      sx={{
        width: drawerWidth,
        flexShrink: 0,
        "& .MuiDrawer-paper": { width: drawerWidth, boxSizing: "border-box", borderRight: "1px solid", borderColor: "divider" }
      }}
    >
      <Toolbar />
      <Box sx={{ overflow: "auto" }}>
        <List>
          {navItems.map((item) => (
            <ListItemButton
              key={item.path}
              component={NavLink}
              to={item.path}
              sx={{
                "&.active": {
                  bgcolor: "action.selected",
                  borderRight: "3px solid",
                  borderColor: "primary.main"
                }
              }}
            >
              <ListItemIcon><item.icon /></ListItemIcon>
              <ListItemText primary={item.label} />
            </ListItemButton>
          ))}
        </List>
      </Box>
    </Drawer>
  );
}

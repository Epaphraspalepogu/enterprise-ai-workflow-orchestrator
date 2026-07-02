import { Badge, Drawer, IconButton, List, ListItemText, ListItemButton, Typography } from "@mui/material";
import NotificationsIcon from "@mui/icons-material/Notifications";
import { useUiStore } from "@/stores/uiStore";

const notifications = [
  "Execution exe_901 failed at node tool.payment",
  "Policy violation detected on workflow wf_8f2a",
  "Worker pool utilization above 85%"
];

export function NotificationCenter() {
  const open = useUiStore((state) => state.notificationsOpen);
  const toggle = useUiStore((state) => state.toggleNotifications);

  return (
    <>
      <IconButton color="inherit" onClick={toggle}>
        <Badge color="error" badgeContent={notifications.length}>
          <NotificationsIcon />
        </Badge>
      </IconButton>
      <Drawer anchor="right" open={open} onClose={toggle}>
        <Typography variant="h6" sx={{ p: 2 }}>Notifications</Typography>
        <List sx={{ minWidth: 360 }}>
          {notifications.map((message) => (
            <ListItemButton key={message}>
              <ListItemText primary={message} />
            </ListItemButton>
          ))}
        </List>
      </Drawer>
    </>
  );
}

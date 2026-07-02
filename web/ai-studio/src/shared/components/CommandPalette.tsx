import { Dialog, DialogContent, List, ListItemButton, ListItemText, TextField } from "@mui/material";
import { useMemo, useState } from "react";
import { useNavigate } from "react-router-dom";
import { useUiStore } from "@/stores/uiStore";

const commands = [
  { label: "Open Dashboard", path: "/dashboard" },
  { label: "Open Workflow Designer", path: "/workflows/designer" },
  { label: "Open Executions", path: "/executions" },
  { label: "Open Monitoring", path: "/monitoring" }
];

export function CommandPalette() {
  const navigate = useNavigate();
  const open = useUiStore((state) => state.commandPaletteOpen);
  const toggle = useUiStore((state) => state.toggleCommandPalette);
  const [query, setQuery] = useState("");

  const filtered = useMemo(
    () => commands.filter((command) => command.label.toLowerCase().includes(query.toLowerCase())),
    [query]
  );

  return (
    <Dialog open={open} onClose={toggle} fullWidth maxWidth="sm">
      <DialogContent>
        <TextField fullWidth placeholder="Search commands" value={query} onChange={(e) => setQuery(e.target.value)} />
        <List>
          {filtered.map((command) => (
            <ListItemButton
              key={command.path}
              onClick={() => {
                navigate(command.path);
                toggle();
              }}
            >
              <ListItemText primary={command.label} />
            </ListItemButton>
          ))}
        </List>
      </DialogContent>
    </Dialog>
  );
}

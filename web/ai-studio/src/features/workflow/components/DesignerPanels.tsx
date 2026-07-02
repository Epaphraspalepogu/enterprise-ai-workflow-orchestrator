import { Button, Card, CardContent, Divider, List, ListItemText, ListItemButton, Stack, Typography } from "@mui/material";

export function DesignerPanels() {
  return (
    <Stack direction={{ xs: "column", lg: "row" }} spacing={2}>
      <Card sx={{ minWidth: 260 }}>
        <CardContent>
          <Typography variant="h6">Node Palette</Typography>
          <Divider sx={{ my: 1 }} />
          <List dense>
            {[
              "Trigger",
              "Condition",
              "Loop",
              "Parallel Branch",
              "Prompt",
              "Agent",
              "Tool",
              "Knowledge",
              "Approval",
              "Policy"
            ].map((node) => (
              <ListItemButton key={node}><ListItemText primary={node} /></ListItemButton>
            ))}
          </List>
        </CardContent>
      </Card>
      <Card sx={{ minWidth: 300 }}>
        <CardContent>
          <Typography variant="h6">Inspector</Typography>
          <Divider sx={{ my: 1 }} />
          <Stack spacing={1}>
            <Typography variant="body2" color="text.secondary">Select a node to edit properties, retries, timeout, and execution policies.</Typography>
            <Button variant="contained">Validate Workflow</Button>
            <Button variant="outlined">Auto Layout</Button>
            <Button variant="outlined">Undo</Button>
            <Button variant="outlined">Redo</Button>
          </Stack>
        </CardContent>
      </Card>
    </Stack>
  );
}

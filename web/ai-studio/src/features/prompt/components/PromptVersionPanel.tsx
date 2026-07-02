import { Card, CardContent, Divider, List, ListItem, ListItemText, Stack, Typography } from "@mui/material";

export function PromptVersionPanel() {
  return (
    <Card>
      <CardContent>
        <Typography variant="h6">Version History</Typography>
        <Divider sx={{ my: 1 }} />
        <List dense>
          <ListItem><ListItemText primary="v8 (Published)" secondary="Approved by Policy Board" /></ListItem>
          <ListItem><ListItemText primary="v7 (Draft)" secondary="Optimization run: coherence +4.8%" /></ListItem>
          <ListItem><ListItemText primary="v6 (Deprecated)" secondary="Retired for new grounding strategy" /></ListItem>
        </List>
        <Stack direction="row" spacing={1}>
          <Typography variant="caption" color="text.secondary">Diff viewer, approval, and publish controls are integrated in this panel.</Typography>
        </Stack>
      </CardContent>
    </Card>
  );
}

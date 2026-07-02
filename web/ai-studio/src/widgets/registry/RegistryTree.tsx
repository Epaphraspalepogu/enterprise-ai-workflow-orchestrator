import { Card, CardContent, Divider, List, ListItem, ListItemText, Stack, Typography } from "@mui/material";

export function RegistryTree() {
  return (
    <Card>
      <CardContent>
        <Typography variant="h6" sx={{ mb: 1 }}>Registry Assets</Typography>
        <Stack spacing={1}>
          <Divider />
          <Typography variant="subtitle2">Agents</Typography>
          <List dense>
            <ListItem><ListItemText primary="support-classifier:v4" secondary="Owner: platform-ops" /></ListItem>
          </List>
          <Typography variant="subtitle2">Tools</Typography>
          <List dense>
            <ListItem><ListItemText primary="crm.lookup:v2" secondary="Provider: Salesforce" /></ListItem>
          </List>
          <Typography variant="subtitle2">Prompts</Typography>
          <List dense>
            <ListItem><ListItemText primary="support-triage:v8" secondary="Status: Published" /></ListItem>
          </List>
        </Stack>
      </CardContent>
    </Card>
  );
}

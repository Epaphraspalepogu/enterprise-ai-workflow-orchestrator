import { Card, CardContent, FormControlLabel, Stack, Switch, Typography } from "@mui/material";

export default function SettingsPage() {
  return (
    <Stack spacing={2}>
      <Typography variant="h4">Settings</Typography>
      <Card>
        <CardContent>
          <Stack spacing={1}>
            <FormControlLabel control={<Switch defaultChecked />} label="Enable keyboard-first navigation" />
            <FormControlLabel control={<Switch defaultChecked />} label="Enable high-density layout" />
            <FormControlLabel control={<Switch defaultChecked />} label="Show policy checks inline" />
          </Stack>
        </CardContent>
      </Card>
    </Stack>
  );
}

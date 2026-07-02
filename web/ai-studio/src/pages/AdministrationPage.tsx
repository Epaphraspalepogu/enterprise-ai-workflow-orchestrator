import { Card, CardContent, Grid2 as Grid, Stack, Typography } from "@mui/material";

const sections = [
  "Users",
  "Organizations",
  "Roles",
  "Permissions",
  "Workspaces",
  "Projects",
  "Policies",
  "Audit"
];

export default function AdministrationPage() {
  return (
    <Stack spacing={2}>
      <Typography variant="h4">Administration Console</Typography>
      <Grid container spacing={2}>
        {sections.map((section) => (
          <Grid size={{ xs: 12, md: 3 }} key={section}>
            <Card><CardContent><Typography variant="subtitle1">{section}</Typography></CardContent></Card>
          </Grid>
        ))}
      </Grid>
    </Stack>
  );
}

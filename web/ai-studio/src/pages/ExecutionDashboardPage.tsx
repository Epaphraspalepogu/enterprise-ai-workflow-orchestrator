import { Grid2 as Grid, Stack, Typography } from "@mui/material";
import { ExecutionGraph } from "@/widgets/execution/ExecutionGraph";
import { ExecutionTimeline } from "@/widgets/execution/ExecutionTimeline";

export default function ExecutionDashboardPage() {
  return (
    <Stack spacing={2}>
      <Typography variant="h4">Execution Dashboard</Typography>
      <Typography variant="body2" color="text.secondary">Live execution graph, timeline, logs, retries, checkpoint history, and replay insights.</Typography>
      <Grid container spacing={2}>
        <Grid size={{ xs: 12, lg: 8 }}><ExecutionGraph /></Grid>
        <Grid size={{ xs: 12, lg: 4 }}><ExecutionTimeline /></Grid>
      </Grid>
    </Stack>
  );
}

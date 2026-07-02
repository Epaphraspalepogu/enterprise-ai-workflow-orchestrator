import { Alert, Grid2 as Grid, Skeleton, Stack } from "@mui/material";
import { useDashboardSummary } from "@/hooks/useDashboardSummary";
import { DashboardOverview } from "@/features/dashboard/components/DashboardOverview";
import { ExecutionGraph } from "@/widgets/execution/ExecutionGraph";
import { ExecutionTimeline } from "@/widgets/execution/ExecutionTimeline";

export default function DashboardPage() {
  const { data, isPending, error } = useDashboardSummary();

  if (isPending) {
    return <Skeleton variant="rectangular" height={420} />;
  }

  if (error || !data) {
    return <Alert severity="error">Failed to load dashboard summary.</Alert>;
  }

  return (
    <Stack spacing={2}>
      <DashboardOverview summary={data} />
      <Grid container spacing={2}>
        <Grid size={{ xs: 12, lg: 7 }}><ExecutionGraph /></Grid>
        <Grid size={{ xs: 12, lg: 5 }}><ExecutionTimeline /></Grid>
      </Grid>
    </Stack>
  );
}

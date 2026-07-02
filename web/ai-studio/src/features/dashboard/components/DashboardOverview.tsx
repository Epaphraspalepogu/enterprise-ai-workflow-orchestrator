import { Grid2 as Grid, Typography } from "@mui/material";
import { MetricsCard } from "@/shared/components/MetricsCard";
import type { DashboardSummary } from "@/api/contracts";

interface DashboardOverviewProps {
  summary: DashboardSummary;
}

export function DashboardOverview({ summary }: DashboardOverviewProps) {
  return (
    <>
      <Typography variant="h4">Platform Overview</Typography>
      <Grid container spacing={2}>
        <Grid size={{ xs: 12, md: 4 }}><MetricsCard label="Running Executions" value={String(summary.runningExecutions)} /></Grid>
        <Grid size={{ xs: 12, md: 4 }}><MetricsCard label="Workflow Count" value={String(summary.workflowCount)} /></Grid>
        <Grid size={{ xs: 12, md: 4 }}><MetricsCard label="Failure Rate" value={`${summary.failureRate}%`} /></Grid>
        <Grid size={{ xs: 12, md: 4 }}><MetricsCard label="Token Usage" value={summary.tokenUsage.toLocaleString()} /></Grid>
        <Grid size={{ xs: 12, md: 4 }}><MetricsCard label="Estimated Cost" value={`$${summary.estimatedCost.toFixed(2)}`} /></Grid>
      </Grid>
    </>
  );
}

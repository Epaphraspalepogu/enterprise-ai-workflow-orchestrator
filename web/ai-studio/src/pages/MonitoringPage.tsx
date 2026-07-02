import { Alert, Grid2 as Grid, Stack, Typography } from "@mui/material";
import { useMonitoringMetrics } from "@/hooks/useMonitoringMetrics";
import { MonitoringCharts } from "@/features/monitoring/components/MonitoringCharts";
import { MetricsCard } from "@/shared/components/MetricsCard";

export default function MonitoringPage() {
  const { data, error } = useMonitoringMetrics();

  if (error) {
    return <Alert severity="error">Failed to load monitoring metrics.</Alert>;
  }

  return (
    <Stack spacing={2}>
      <Typography variant="h4">Live Monitoring</Typography>
      <Grid container spacing={2}>
        <Grid size={{ xs: 12, md: 3 }}><MetricsCard label="Worker Utilization" value="78%" trend="+4%" /></Grid>
        <Grid size={{ xs: 12, md: 3 }}><MetricsCard label="Throughput" value="482/min" trend="+11%" /></Grid>
        <Grid size={{ xs: 12, md: 3 }}><MetricsCard label="Error Rate" value="1.2%" trend="-0.3%" /></Grid>
        <Grid size={{ xs: 12, md: 3 }}><MetricsCard label="Queue Depth" value="123" trend="-18" /></Grid>
      </Grid>
      <MonitoringCharts metrics={data ?? []} />
    </Stack>
  );
}

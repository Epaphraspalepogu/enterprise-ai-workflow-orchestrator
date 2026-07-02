import { Card, CardContent, Typography } from "@mui/material";
import { Line, LineChart, ResponsiveContainer, Tooltip, XAxis, YAxis } from "recharts";
import type { MetricPoint } from "@/api/contracts";

interface MonitoringChartsProps {
  metrics: MetricPoint[];
}

export function MonitoringCharts({ metrics }: MonitoringChartsProps) {
  return (
    <Card>
      <CardContent>
        <Typography variant="h6" sx={{ mb: 1 }}>Execution Throughput</Typography>
        <ResponsiveContainer width="100%" height={280}>
          <LineChart data={metrics}>
            <XAxis dataKey="timestamp" hide />
            <YAxis />
            <Tooltip />
            <Line dataKey="value" stroke="#1e90ff" strokeWidth={2} dot={false} />
          </LineChart>
        </ResponsiveContainer>
      </CardContent>
    </Card>
  );
}

import { Card, CardContent, Typography } from "@mui/material";
import { Bar, BarChart, CartesianGrid, ResponsiveContainer, Tooltip, XAxis, YAxis } from "recharts";

const data = [
  { node: "trigger", duration: 120 },
  { node: "agent", duration: 420 },
  { node: "tool", duration: 290 },
  { node: "policy", duration: 90 }
];

export function ExecutionGraph() {
  return (
    <Card>
      <CardContent>
        <Typography variant="h5" sx={{ mb: 1 }}>Node Duration Graph</Typography>
        <ResponsiveContainer width="100%" height={260}>
          <BarChart data={data}>
            <CartesianGrid strokeDasharray="3 3" />
            <XAxis dataKey="node" />
            <YAxis />
            <Tooltip />
            <Bar dataKey="duration" fill="#ff6b35" />
          </BarChart>
        </ResponsiveContainer>
      </CardContent>
    </Card>
  );
}

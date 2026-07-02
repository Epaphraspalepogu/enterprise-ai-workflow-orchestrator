import { Card, CardContent, Stack, Typography } from "@mui/material";
import { motion } from "framer-motion";

interface MetricsCardProps {
  label: string;
  value: string;
  trend?: string;
}

export function MetricsCard({ label, value, trend }: MetricsCardProps) {
  return (
    <Card component={motion.div} whileHover={{ y: -4 }} transition={{ duration: 0.2 }}>
      <CardContent>
        <Stack spacing={1}>
          <Typography variant="body2" color="text.secondary">{label}</Typography>
          <Typography variant="h4">{value}</Typography>
          {trend ? <Typography variant="caption" color="text.secondary">{trend}</Typography> : null}
        </Stack>
      </CardContent>
    </Card>
  );
}

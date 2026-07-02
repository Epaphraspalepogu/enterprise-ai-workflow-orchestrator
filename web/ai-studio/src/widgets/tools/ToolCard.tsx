import { Card, CardContent, Stack, Typography } from "@mui/material";
import { StatusBadge } from "@/shared/components/StatusBadge";

interface ToolCardProps {
  name: string;
  provider: string;
  capability: string;
  status: string;
}

export function ToolCard({ name, provider, capability, status }: ToolCardProps) {
  return (
    <Card>
      <CardContent>
        <Stack spacing={1}>
          <Typography variant="subtitle1">{name}</Typography>
          <Typography variant="body2" color="text.secondary">Provider: {provider}</Typography>
          <Typography variant="body2" color="text.secondary">Capability: {capability}</Typography>
          <StatusBadge status={status} />
        </Stack>
      </CardContent>
    </Card>
  );
}

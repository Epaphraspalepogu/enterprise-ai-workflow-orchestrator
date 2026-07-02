import { Card, CardContent, Stack, Typography } from "@mui/material";
import { StatusBadge } from "@/shared/components/StatusBadge";

interface AgentCardProps {
  name: string;
  model: string;
  status: string;
}

export function AgentCard({ name, model, status }: AgentCardProps) {
  return (
    <Card>
      <CardContent>
        <Stack spacing={1}>
          <Typography variant="subtitle1">{name}</Typography>
          <Typography variant="body2" color="text.secondary">Model: {model}</Typography>
          <StatusBadge status={status} />
        </Stack>
      </CardContent>
    </Card>
  );
}

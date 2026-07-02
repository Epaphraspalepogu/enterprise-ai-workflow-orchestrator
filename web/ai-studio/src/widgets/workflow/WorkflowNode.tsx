import { Card, Chip, Stack, Typography } from "@mui/material";

interface WorkflowNodeProps {
  label: string;
  status: string;
}

export function WorkflowNode({ label, status }: WorkflowNodeProps) {
  return (
    <Card sx={{ p: 1.5, minWidth: 180 }}>
      <Stack spacing={1}>
        <Typography variant="subtitle2">{label}</Typography>
        <Chip size="small" label={status} />
      </Stack>
    </Card>
  );
}

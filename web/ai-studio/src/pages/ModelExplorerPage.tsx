import { Card, CardContent, Chip, Stack, Typography } from "@mui/material";

export default function ModelExplorerPage() {
  return (
    <Stack spacing={2}>
      <Typography variant="h4">Model Explorer</Typography>
      <Card>
        <CardContent>
          <Stack direction="row" spacing={1}>
            <Chip label="gpt-4.1" color="success" />
            <Chip label="Latency: 480ms" />
            <Chip label="Cost tier: premium" />
            <Chip label="Safety profile: strict" />
          </Stack>
        </CardContent>
      </Card>
    </Stack>
  );
}

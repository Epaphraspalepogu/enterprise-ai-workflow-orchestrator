import { Card, CardContent, Chip, Stack, Typography } from "@mui/material";

export function KnowledgeViewer() {
  return (
    <Card>
      <CardContent>
        <Stack spacing={2}>
          <Typography variant="h6">Knowledge Retrieval Preview</Typography>
          <Typography variant="body2" color="text.secondary">
            Chunk #201 matched by semantic rank score 0.92 from collection customer_support_playbooks.
          </Typography>
          <Stack direction="row" spacing={1}>
            <Chip label="Rank: 1" />
            <Chip label="Score: 0.92" color="success" />
            <Chip label="Embedding: text-embed-3-large" />
          </Stack>
        </Stack>
      </CardContent>
    </Card>
  );
}

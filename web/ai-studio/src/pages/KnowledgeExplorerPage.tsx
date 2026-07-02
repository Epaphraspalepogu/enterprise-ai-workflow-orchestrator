import { Grid2 as Grid, Stack, Typography } from "@mui/material";
import { KnowledgeViewer } from "@/widgets/knowledge/KnowledgeViewer";

export default function KnowledgeExplorerPage() {
  return (
    <Stack spacing={2}>
      <Typography variant="h4">Knowledge Explorer</Typography>
      <Typography variant="body2" color="text.secondary">Browse collections, documents, chunks, retrieval ranking, and metadata.</Typography>
      <Grid container spacing={2}>
        <Grid size={12}><KnowledgeViewer /></Grid>
      </Grid>
    </Stack>
  );
}

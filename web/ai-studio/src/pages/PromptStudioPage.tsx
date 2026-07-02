import { Grid2 as Grid, Stack, Typography } from "@mui/material";
import { PromptEditor } from "@/widgets/prompt/PromptEditor";
import { PromptVersionPanel } from "@/features/prompt/components/PromptVersionPanel";

export default function PromptStudioPage() {
  return (
    <Stack spacing={2}>
      <Typography variant="h4">Prompt Studio</Typography>
      <Grid container spacing={2}>
        <Grid size={{ xs: 12, lg: 8 }}><PromptEditor content={"# Support triage\nClassify incoming support ticket by intent and severity."} /></Grid>
        <Grid size={{ xs: 12, lg: 4 }}><PromptVersionPanel /></Grid>
      </Grid>
    </Stack>
  );
}

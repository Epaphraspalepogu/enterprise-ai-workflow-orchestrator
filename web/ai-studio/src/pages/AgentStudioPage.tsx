import { Grid2 as Grid, Stack, Typography } from "@mui/material";
import { AgentCard } from "@/widgets/agents/AgentCard";

export default function AgentStudioPage() {
  return (
    <Stack spacing={2}>
      <Typography variant="h4">Agent Studio</Typography>
      <Typography variant="body2" color="text.secondary">Manage capabilities, policies, model assignments, prompts, and memory settings.</Typography>
      <Grid container spacing={2}>
        <Grid size={{ xs: 12, md: 4 }}><AgentCard name="Support Classifier" model="gpt-4.1" status="PUBLISHED" /></Grid>
        <Grid size={{ xs: 12, md: 4 }}><AgentCard name="Fraud Escalation" model="gpt-4o-mini" status="DRAFT" /></Grid>
        <Grid size={{ xs: 12, md: 4 }}><AgentCard name="Policy Reviewer" model="gpt-4.1" status="PUBLISHED" /></Grid>
      </Grid>
    </Stack>
  );
}

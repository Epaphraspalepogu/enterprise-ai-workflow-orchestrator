import { Grid2 as Grid, Stack, Typography } from "@mui/material";
import { ToolCard } from "@/widgets/tools/ToolCard";

export default function ToolExplorerPage() {
  return (
    <Stack spacing={2}>
      <Typography variant="h4">Tool Explorer</Typography>
      <Grid container spacing={2}>
        <Grid size={{ xs: 12, md: 4 }}><ToolCard name="CRM Lookup" provider="Salesforce" capability="customer.lookup" status="PUBLISHED" /></Grid>
        <Grid size={{ xs: 12, md: 4 }}><ToolCard name="Billing Query" provider="Stripe" capability="billing.read" status="PUBLISHED" /></Grid>
        <Grid size={{ xs: 12, md: 4 }}><ToolCard name="Policy Fetch" provider="Internal" capability="policy.query" status="DRAFT" /></Grid>
      </Grid>
    </Stack>
  );
}

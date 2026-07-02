import { Grid2 as Grid, Stack, Typography } from "@mui/material";
import { WorkflowCanvas } from "@/widgets/workflow/WorkflowCanvas";
import { DesignerPanels } from "@/features/workflow/components/DesignerPanels";

export default function WorkflowDesignerPage() {
  return (
    <Stack spacing={2}>
      <Typography variant="h4">Workflow Designer</Typography>
      <Typography variant="body2" color="text.secondary">
        Build production workflows with drag-and-drop nodes, branching logic, validation, auto-layout, and execution visualization.
      </Typography>
      <Grid container spacing={2}>
        <Grid size={{ xs: 12, xl: 8 }}><WorkflowCanvas /></Grid>
        <Grid size={{ xs: 12, xl: 4 }}><DesignerPanels /></Grid>
      </Grid>
    </Stack>
  );
}

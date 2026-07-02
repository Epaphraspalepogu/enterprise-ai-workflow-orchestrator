import { Alert, Card, CardContent, Chip, Stack, Typography } from "@mui/material";
import { DataGrid, type GridColDef } from "@mui/x-data-grid";
import { useWorkflowList } from "@/hooks/useWorkflowList";

const columns: GridColDef[] = [
  { field: "workflowId", headerName: "Workflow ID", flex: 1 },
  { field: "name", headerName: "Name", flex: 1.2 },
  { field: "owner", headerName: "Owner", flex: 1 },
  {
    field: "tags",
    headerName: "Tags",
    flex: 1.2,
    renderCell: (params) => <Stack direction="row" spacing={0.5}>{(params.value as string[]).map((tag) => <Chip key={tag} label={tag} size="small" />)}</Stack>
  },
  { field: "version", headerName: "Version", flex: 0.8 },
  { field: "status", headerName: "Publishing Status", flex: 1 }
];

export default function WorkflowExplorerPage() {
  const { data, error } = useWorkflowList();

  if (error) {
    return <Alert severity="error">Failed to load workflows.</Alert>;
  }

  return (
    <Stack spacing={2}>
      <Typography variant="h4">Workflow Explorer</Typography>
      <Card>
        <CardContent sx={{ height: 560 }}>
          <DataGrid rows={data?.items ?? []} columns={columns} getRowId={(row) => row.workflowId} />
        </CardContent>
      </Card>
    </Stack>
  );
}

import { Stack, Typography } from "@mui/material";
import { RegistryTree } from "@/widgets/registry/RegistryTree";

export default function RegistryExplorerPage() {
  return (
    <Stack spacing={2}>
      <Typography variant="h4">Registry Explorer</Typography>
      <Typography variant="body2" color="text.secondary">Browse metadata, versions, dependencies, ownership, and publish status across registries.</Typography>
      <RegistryTree />
    </Stack>
  );
}

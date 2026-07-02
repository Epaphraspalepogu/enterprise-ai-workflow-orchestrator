import { Chip } from "@mui/material";

const colorMap: Record<string, "default" | "success" | "warning" | "error" | "info"> = {
  RUNNING: "info",
  SUCCEEDED: "success",
  FAILED: "error",
  DRAFT: "default",
  PUBLISHED: "success",
  DEPRECATED: "warning"
};

interface StatusBadgeProps {
  status: string;
}

export function StatusBadge({ status }: StatusBadgeProps) {
  return <Chip size="small" color={colorMap[status] ?? "default"} label={status} />;
}

import { Alert, AlertTitle, Button, Stack } from "@mui/material";
import { Component, ReactNode } from "react";

interface AppErrorBoundaryProps {
  children: ReactNode;
}

interface AppErrorBoundaryState {
  hasError: boolean;
}

export class AppErrorBoundary extends Component<AppErrorBoundaryProps, AppErrorBoundaryState> {
  constructor(props: AppErrorBoundaryProps) {
    super(props);
    this.state = { hasError: false };
  }

  static getDerivedStateFromError() {
    return { hasError: true };
  }

  render() {
    if (this.state.hasError) {
      return (
        <Stack sx={{ p: 4 }}>
          <Alert severity="error">
            <AlertTitle>Unhandled UI Error</AlertTitle>
            The current view failed. You can refresh and continue.
            <Button onClick={() => window.location.reload()} sx={{ mt: 1 }} variant="outlined">Refresh</Button>
          </Alert>
        </Stack>
      );
    }
    return this.props.children;
  }
}

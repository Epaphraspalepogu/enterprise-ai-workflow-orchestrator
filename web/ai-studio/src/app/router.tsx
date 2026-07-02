import { lazy, Suspense, type ReactElement } from "react";
import { Navigate, createBrowserRouter } from "react-router-dom";
import { AppLayout } from "@/layouts/AppLayout";
import { ProtectedRoute } from "@/app/ProtectedRoute";
import { AppErrorBoundary } from "@/shared/components/AppErrorBoundary";
import { CircularProgress, Stack } from "@mui/material";

const DashboardPage = lazy(() => import("@/pages/DashboardPage"));
const WorkflowDesignerPage = lazy(() => import("@/pages/WorkflowDesignerPage"));
const WorkflowExplorerPage = lazy(() => import("@/pages/WorkflowExplorerPage"));
const ExecutionDashboardPage = lazy(() => import("@/pages/ExecutionDashboardPage"));
const PromptStudioPage = lazy(() => import("@/pages/PromptStudioPage"));
const AgentStudioPage = lazy(() => import("@/pages/AgentStudioPage"));
const ToolExplorerPage = lazy(() => import("@/pages/ToolExplorerPage"));
const KnowledgeExplorerPage = lazy(() => import("@/pages/KnowledgeExplorerPage"));
const RegistryExplorerPage = lazy(() => import("@/pages/RegistryExplorerPage"));
const ModelExplorerPage = lazy(() => import("@/pages/ModelExplorerPage"));
const SchedulerPage = lazy(() => import("@/pages/SchedulerPage"));
const MonitoringPage = lazy(() => import("@/pages/MonitoringPage"));
const AdministrationPage = lazy(() => import("@/pages/AdministrationPage"));
const SettingsPage = lazy(() => import("@/pages/SettingsPage"));
const UserProfilePage = lazy(() => import("@/pages/UserProfilePage"));

function Loader() {
  return (
    <Stack alignItems="center" justifyContent="center" sx={{ minHeight: "70vh" }}>
      <CircularProgress />
    </Stack>
  );
}

const withSuspense = (node: ReactElement) => <Suspense fallback={<Loader />}>{node}</Suspense>;

export const router = createBrowserRouter([
  {
    path: "/",
    element: (
      <AppErrorBoundary>
        <ProtectedRoute>
          <AppLayout />
        </ProtectedRoute>
      </AppErrorBoundary>
    ),
    children: [
      { index: true, element: <Navigate to="/dashboard" replace /> },
      { path: "dashboard", element: withSuspense(<DashboardPage />) },
      { path: "workflows/designer", element: withSuspense(<WorkflowDesignerPage />) },
      { path: "workflows/explorer", element: withSuspense(<WorkflowExplorerPage />) },
      { path: "executions", element: withSuspense(<ExecutionDashboardPage />) },
      { path: "prompts", element: withSuspense(<PromptStudioPage />) },
      { path: "agents", element: withSuspense(<AgentStudioPage />) },
      { path: "tools", element: withSuspense(<ToolExplorerPage />) },
      { path: "knowledge", element: withSuspense(<KnowledgeExplorerPage />) },
      { path: "registry", element: withSuspense(<RegistryExplorerPage />) },
      { path: "models", element: withSuspense(<ModelExplorerPage />) },
      { path: "scheduler", element: withSuspense(<SchedulerPage />) },
      { path: "monitoring", element: withSuspense(<MonitoringPage />) },
      { path: "admin", element: withSuspense(<AdministrationPage />) },
      { path: "settings", element: withSuspense(<SettingsPage />) },
      { path: "profile", element: withSuspense(<UserProfilePage />) }
    ]
  }
]);

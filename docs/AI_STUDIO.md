# AI Studio Frontend Architecture

## 1. Purpose
AI Studio is the primary enterprise frontend for the orchestration platform. It provides workflow design, runtime observability, asset lifecycle management, and administrative operations over the Enterprise API Platform contracts.

## 2. Technology Stack
- React 19
- TypeScript
- Vite
- React Router (nested and lazy routes)
- TanStack Query (server state)
- Zustand (UI/session/theme state)
- React Flow (`@xyflow/react`) for workflow canvas
- Monaco editor for Prompt Studio
- Material UI design system foundation
- Recharts for dashboard and monitoring visualizations
- Framer Motion for purposeful motion

## 3. Frontend Module Location
- `web/ai-studio`

## 4. Feature-Based Architecture
Top-level frontend structure:
- `src/app` application bootstrap, query client, router, protected route
- `src/shared` reusable components, types, utilities
- `src/features` feature-specific composites
- `src/pages` route page entry points
- `src/widgets` domain widgets and reusable surface components
- `src/layouts` global layout and shell composition
- `src/hooks` query and performance hooks
- `src/services` API assembly and telemetry contracts
- `src/api` typed contracts and adapters
- `src/stores` Zustand stores for local UI/session/theme state
- `src/themes` design tokens and MUI theme factory
- `src/assets` static assets
- `src/test` testing harness and suite

## 5. Navigation Model
Primary left navigation:
- Dashboard
- Workflow Designer
- Workflow Explorer
- Execution Dashboard
- Prompt Studio
- Agent Studio
- Tool Explorer
- Knowledge Explorer
- Registry Explorer
- Model Explorer
- Scheduler
- Monitoring
- Administration
- Settings
- Profile

Global header includes:
- environment switcher
- command palette trigger
- notification center
- theme toggle

## 6. Routing and Composition
Implemented routing capabilities:
- nested route tree under `AppLayout`
- lazy-loaded page modules
- protected route guard
- global error boundary wrapping routed content

```mermaid
flowchart TD
    A[App] --> B[QueryClientProvider]
    B --> C[ThemeProvider]
    C --> D[RouterProvider]
    D --> E[ProtectedRoute]
    E --> F[AppLayout]
    F --> G[TopNavigation]
    F --> H[SideNavigation]
    F --> I[Outlet]
    I --> J[Feature Page]
```

## 7. State Management Strategy
Server state:
- TanStack Query for API fetches and cache lifecycle.

Client/UI state:
- Zustand stores for:
  - theme mode
  - session/user shell state
  - command palette and notifications visibility

Separation principle:
- server state never duplicated in local UI stores.

## 8. API Integration Model
Contracts are interface-first and backend-provider agnostic.

Core files:
- `src/api/contracts.ts` typed interfaces for workflow, execution, prompt, agent, tool, knowledge, registry, scheduler, monitoring, dashboard
- `src/api/httpClient.ts` HTTP transport abstraction
- `src/api/adapters.ts` REST adapter implementations over interfaces
- `src/services/apiService.ts` concrete assembly binding base URL and adapters

No backend business logic or auth provider implementation exists in frontend.

RC1 runtime integration:
- Default API base URL: `http://localhost:8080` (override with `VITE_API_BASE_URL`)
- Adapters support both contract-native payloads and API resource envelopes
- CORS is enabled on backend for local AI Studio origin (`http://localhost:5173`)

## 9. Design System
Implemented foundation:
- color tokens for light/dark themes
- typography system with heading/body separation
- spacing and panel/card visual language
- status chips/badges
- metrics cards
- breadcrumbs
- notifications panel
- command palette dialog
- responsive two-pane enterprise shell
- accessibility validation through automated tests

Theme support:
- runtime light/dark toggle through Zustand
- MUI theme factory generated from token sets

## 10. Main Page Coverage
Implemented routes/pages:
- Dashboard
- Workflow Designer
- Workflow Explorer
- Execution Dashboard
- Prompt Studio
- Agent Studio
- Tool Explorer
- Knowledge Explorer
- Registry Explorer
- Model Explorer
- Scheduler
- Monitoring
- Administration
- Settings
- User Profile

## 11. Key Reusable Components
- `WorkflowNode`
- `WorkflowCanvas`
- `ExecutionTimeline`
- `ExecutionGraph`
- `PromptEditor`
- `RegistryTree`
- `KnowledgeViewer`
- `AgentCard`
- `ToolCard`
- `SearchBar`
- `CommandPalette`
- `SideNavigation`
- `TopNavigation`
- `AppBreadcrumbs`
- `NotificationCenter`
- `MetricsCard`
- `StatusBadge`

## 12. Observability Contracts
Frontend observability abstractions:
- analytics event contract
- error tracking contract
- performance metric contract

Files:
- `src/services/telemetry.ts`
- `src/hooks/usePerformanceTrace.ts`

## 13. Testing Coverage
Implemented test suites:
- component test (`DashboardPage.test.tsx`)
- hook test (`hooks.test.tsx`)
- routing test (`routing.test.tsx`)
- store test (`store.test.ts`)
- integration adapter test (`integration-api.test.ts`)
- accessibility test (`a11y.test.tsx`)

All tests pass with Vitest.

## 14. Component Hierarchy
```mermaid
flowchart LR
    App --> AppLayout
    AppLayout --> TopNavigation
    AppLayout --> SideNavigation
    AppLayout --> AppBreadcrumbs
    AppLayout --> CommandPalette
    AppLayout --> PageModules
    PageModules --> FeatureComponents
    FeatureComponents --> Widgets
    Widgets --> SharedComponents
```

## 15. Extension Points
- Add feature-specific API adapters without changing page contracts.
- Add route-level module federation or microfrontend boundaries if needed.
- Add advanced RBAC-driven nav filtering from API claims.
- Add real-time stream adapters for WebSocket/GraphQL subscriptions.
- Extend telemetry sink from console to enterprise analytics pipeline.

## 16. Delivery Boundaries
This phase intentionally excludes:
- authentication provider implementation
- backend business logic
- infrastructure and deployment automation

This frontend uses backend interfaces only, aligned with existing platform contracts.

RC1 demo behavior:
- Dashboard, Workflow Explorer, Monitoring, and asset pages are populated via seeded backend data.
- End-to-end workflow execution is available through backend workflow execute endpoint.
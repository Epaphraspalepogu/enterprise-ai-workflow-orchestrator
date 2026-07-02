import { createTheme } from "@mui/material/styles";
import { tokens } from "@/themes/tokens";

export type ThemeMode = "light" | "dark";

export function createStudioTheme(mode: ThemeMode) {
  const palette = tokens[mode];

  return createTheme({
    palette: {
      mode,
      background: {
        default: palette.bg,
        paper: palette.surface
      },
      primary: {
        main: palette.primary
      },
      secondary: {
        main: palette.secondary
      },
      success: {
        main: palette.success
      },
      warning: {
        main: palette.warning
      },
      error: {
        main: palette.danger
      },
      text: {
        primary: palette.text,
        secondary: palette.subtleText
      },
      divider: palette.border
    },
    shape: {
      borderRadius: 10
    },
    typography: {
      fontFamily: "var(--studio-font-body)",
      h1: { fontFamily: "var(--studio-font-heading)", fontWeight: 700 },
      h2: { fontFamily: "var(--studio-font-heading)", fontWeight: 700 },
      h3: { fontFamily: "var(--studio-font-heading)", fontWeight: 700 },
      h4: { fontFamily: "var(--studio-font-heading)", fontWeight: 700 },
      h5: { fontFamily: "var(--studio-font-heading)", fontWeight: 700 }
    },
    components: {
      MuiCard: {
        styleOverrides: {
          root: {
            border: `1px solid ${palette.border}`,
            backgroundColor: palette.surface,
            backgroundImage: "none"
          }
        }
      }
    }
  });
}

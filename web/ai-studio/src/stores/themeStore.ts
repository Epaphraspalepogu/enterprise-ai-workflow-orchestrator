import { create } from "zustand";
import type { ThemeMode } from "@/themes/studioTheme";

interface ThemeStore {
  mode: ThemeMode;
  toggleMode: () => void;
}

export const useThemeStore = create<ThemeStore>((set) => ({
  mode: "light",
  toggleMode: () => set((state) => ({ mode: state.mode === "light" ? "dark" : "light" }))
}));

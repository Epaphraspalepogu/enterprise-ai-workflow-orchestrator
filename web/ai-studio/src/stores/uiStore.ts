import { create } from "zustand";

interface UiStore {
  commandPaletteOpen: boolean;
  notificationsOpen: boolean;
  toggleCommandPalette: () => void;
  toggleNotifications: () => void;
}

export const useUiStore = create<UiStore>((set) => ({
  commandPaletteOpen: false,
  notificationsOpen: false,
  toggleCommandPalette: () => set((state) => ({ commandPaletteOpen: !state.commandPaletteOpen })),
  toggleNotifications: () => set((state) => ({ notificationsOpen: !state.notificationsOpen }))
}));

import { create } from "zustand";

interface SessionStore {
  isAuthenticated: boolean;
  userName: string;
  role: string;
  setUser: (userName: string, role: string) => void;
}

export const useSessionStore = create<SessionStore>((set) => ({
  isAuthenticated: true,
  userName: "Platform Operator",
  role: "admin",
  setUser: (userName, role) => set({ userName, role, isAuthenticated: true })
}));

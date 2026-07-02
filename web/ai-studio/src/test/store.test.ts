import { useThemeStore } from "@/stores/themeStore";

describe("themeStore", () => {
  it("toggles theme mode", () => {
    const before = useThemeStore.getState().mode;
    useThemeStore.getState().toggleMode();
    const after = useThemeStore.getState().mode;
    expect(before).not.toBe(after);
  });
});

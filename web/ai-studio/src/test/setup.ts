import "@testing-library/jest-dom";
import { toHaveNoViolations } from "jest-axe";

expect.extend(toHaveNoViolations);

class ResizeObserverMock {
	observe() {}
	unobserve() {}
	disconnect() {}
}

if (!globalThis.ResizeObserver) {
	// Recharts needs ResizeObserver in tests.
	globalThis.ResizeObserver = ResizeObserverMock as unknown as typeof ResizeObserver;
}

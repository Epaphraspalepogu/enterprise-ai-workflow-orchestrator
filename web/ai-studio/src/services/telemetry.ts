export interface AnalyticsEvent {
  name: string;
  timestamp: string;
  metadata?: Record<string, string | number | boolean>;
}

export interface FrontendTelemetry {
  trackEvent(event: AnalyticsEvent): void;
  trackError(error: Error, context: string): void;
  trackPerformance(metric: string, value: number): void;
}

export class ConsoleTelemetry implements FrontendTelemetry {
  trackEvent(event: AnalyticsEvent): void {
    console.info("[telemetry:event]", event);
  }

  trackError(error: Error, context: string): void {
    console.error("[telemetry:error]", context, error.message);
  }

  trackPerformance(metric: string, value: number): void {
    console.info("[telemetry:perf]", metric, value);
  }
}

export const telemetry: FrontendTelemetry = new ConsoleTelemetry();

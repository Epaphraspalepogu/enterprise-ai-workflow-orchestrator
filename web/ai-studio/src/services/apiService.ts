import { createApiClients } from "@/api/adapters";
import { FetchHttpClient } from "@/api/httpClient";

const baseUrl = import.meta.env.VITE_API_BASE_URL ?? "http://localhost:8080";

const httpClient = new FetchHttpClient(baseUrl);

export const apiService = createApiClients(httpClient);

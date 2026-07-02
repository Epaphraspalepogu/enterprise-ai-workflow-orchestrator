FROM node:22-alpine AS build
WORKDIR /app
COPY web/ai-studio/package*.json ./
RUN npm ci
COPY web/ai-studio ./
RUN npm run build

FROM nginx:1.27-alpine
COPY --from=build /app/dist /usr/share/nginx/html
RUN addgroup -S orchestrator && adduser -S orchestrator -G orchestrator
RUN chown -R orchestrator:orchestrator /usr/share/nginx/html
USER orchestrator
EXPOSE 80
HEALTHCHECK --interval=30s --timeout=5s --start-period=15s --retries=3 \
  CMD wget -qO- http://localhost:80/ || exit 1
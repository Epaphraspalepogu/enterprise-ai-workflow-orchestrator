#!/usr/bin/env bash
set -euo pipefail

: "${PGHOST:?PGHOST is required}"
: "${PGUSER:?PGUSER is required}"
: "${PGDATABASE:?PGDATABASE is required}"

ts=$(date +"%Y%m%d%H%M%S")
pg_dump --format=custom --file="backup-${PGDATABASE}-${ts}.dump" "$PGDATABASE"
echo "Backup completed"
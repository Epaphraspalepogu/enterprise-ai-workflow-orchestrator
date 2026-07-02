#!/usr/bin/env bash
set -euo pipefail

if [ "$#" -ne 1 ]; then
  echo "usage: $0 <backup-file>"
  exit 1
fi

: "${PGHOST:?PGHOST is required}"
: "${PGUSER:?PGUSER is required}"
: "${PGDATABASE:?PGDATABASE is required}"

pg_restore --clean --if-exists --dbname="$PGDATABASE" "$1"
echo "Restore completed"
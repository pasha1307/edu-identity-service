#!/usr/bin/env bash
#
# Simple health check script for identity-service.
# Returns exit code 0 if healthy, non-zero otherwise.

set -euo pipefail

HOST="${HOST:-localhost}"
PORT="${PORT:-8080}"
HEALTH_PATH="${HEALTH_PATH:-/actuator/health}"

URL="http://${HOST}:${PORT}${HEALTH_PATH}"

echo "Checking health at: ${URL}"

status_code=$(curl -s -o /dev/null -w "%{http_code}" "$URL" || echo "000")

if [[ "$status_code" == "200" ]]; then
  echo "OK - Service is healthy (HTTP ${status_code})"
  exit 0
else
  echo "CRITICAL - Service unhealthy or unreachable (HTTP ${status_code})"
  exit 1
fi

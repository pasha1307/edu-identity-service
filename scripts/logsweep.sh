#!/usr/bin/env bash
#
# Extract recent ERROR/WORN entries from app.log
#
# Usage:
#   .scripts//logsweep.sh   # last 15 minutes by default
#   .scripts//logsweep.sh 30 # last 30 minutes

set -euo pipefail

LOG_FILE="${LOG_FILE:-logs/app.log}"
LEVELS="${LEVELS:-ERROR|WARN}"
TAIL_LINES="${TAIL_LINES:-200}"

if [[ ! -f "$LOG_FILE" ]]; then
    echo "ERROR: Log file not found: $LOG_FILE"
    exit 1
fi

echo "=== Sweeping $LOG_FILE for $LEVELS"
echo "=== Showing last $TAIL_LINES matching lines"
echo

grep -E "${LEVELS}" "$LOG_FILE" | tail -n "${TAIL_LINES}" || echo "No matching log lines."
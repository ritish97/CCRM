#!/usr/bin/env bash
set -e
ROOT="$(cd "$(dirname "$0")" && pwd)"
mkdir -p "$ROOT/out"
find "$ROOT/src" -name "*.java" > "$ROOT/sources.txt"
javac -d "$ROOT/out" @"$ROOT/sources.txt"
echo "Compiled. Running..."
java -cp "$ROOT/out" edu.ccrm.cli.MainCLI

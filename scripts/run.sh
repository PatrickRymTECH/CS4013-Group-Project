#!/usr/bin/env bash
# Builds and runs the command line application. Run from anywhere.
set -e
cd "$(dirname "$0")/.."
./scripts/build.sh
java -cp out/main ie.ul.records.Main

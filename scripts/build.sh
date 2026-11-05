#!/usr/bin/env bash
# Compiles the application into out/main
set -e
cd "$(dirname "$0")/.."
mkdir -p out/main
find src/main/java -name "*.java" > out/sources-main.txt
javac --release 17 -d out/main @out/sources-main.txt
echo "Build OK -> out/main"

#!/usr/bin/env bash
# Generates the Javadoc HTML into docs/javadoc (a project deliverable)
set -e
cd "$(dirname "$0")/.."
mkdir -p out docs/javadoc
find src/main/java -name "*.java" > out/sources-main.txt
javadoc -d docs/javadoc -protected -author -version @out/sources-main.txt
echo "Javadoc written to docs/javadoc/index.html"

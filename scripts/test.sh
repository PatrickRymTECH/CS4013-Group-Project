#!/usr/bin/env bash
# Builds the app and runs all tests (from the repo root so data/ is found)
set -e
cd "$(dirname "$0")/.."
./scripts/build.sh
mkdir -p out/test
find src/test/java -name "*.java" > out/sources-test.txt
javac --release 17 -cp out/main -d out/test @out/sources-test.txt
java -cp out/main:out/test ie.ul.records.AllTests

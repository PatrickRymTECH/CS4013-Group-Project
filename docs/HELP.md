# How to build and run the UL Student Records System

This is a Java command-line application using CSV files for persistence. It is not an official University of Limerick system.

## Requirements

- JDK 17 or newer (`java -version` and `javac -version` should both work).
- A terminal opened at the repository root.

## Build, test and run

| Task | macOS / Linux / Git Bash | Windows Command Prompt |
|---|---|---|
| Build | `./scripts/build.sh` | `scripts\\build.bat` |
| Test | `./scripts/test.sh` | `scripts\\test.bat` |
| Run | `./scripts/run.sh` | `scripts\\run.bat` |
| Generate Javadoc | `./scripts/javadoc.sh` | `scripts\\javadoc.bat` |

Run from the project root so relative paths to `data/` resolve correctly.

## IntelliJ IDEA

1. Clone the repository and open the project folder in IntelliJ IDEA.
2. Ensure the project SDK is JDK 17 or newer.
3. Mark `src/main/java` as Sources Root and `src/test/java` as Test Sources Root if IntelliJ does not detect them automatically.
4. Run `ie.ul.records.Main` with the project root as the working directory.

## Data files

The `data/` directory contains the CSV fixtures. Headers and field meanings are documented in `DESIGN.md`, section 5. Do not rename columns without updating the repositories, `DataFilesTest` and the documentation together.

## Academic rules and limitations

The first release targets undergraduate taught and taught postgraduate programmes. It implements only a representative subset of UL's 2026/27 regulations. It does not automate every programme-specific rule or replace an Examination Board. Read `DESIGN.md` and `ASSUMPTIONS.md` before interpreting a QCA or progression result.

## Current implementation status

The initial repository contains a menu skeleton and data-file smoke tests. Features shown in the menu may still be placeholders until their service layer is implemented. A successful build does not mean that the academic workflows are complete.

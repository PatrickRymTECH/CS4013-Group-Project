# How to build and run the UL Student Records System

This is a Java command-line application using CSV files for persistence. It is not an official University of Limerick system.

## Requirements

- JDK 17 or newer (`java -version` and `javac -version` should both work).
- A terminal opened at the repository root.

## Build, test and run

| Task | macOS / Linux / Git Bash | Windows Command Prompt |
|---|---|---|
| Build | `./scripts/build.sh` | `scripts\build.bat` |
| Test | `./scripts/test.sh` | `scripts\test.bat` |
| Run | `./scripts/run.sh` | `scripts\run.bat` |
| Generate Javadoc | `./scripts/javadoc.sh` | `scripts\javadoc.bat` |

Run from the project root so relative paths to `data/` resolve correctly.

## IntelliJ IDEA

1. Clone the repository and open the project folder in IntelliJ IDEA.
2. Ensure the project SDK is JDK 17 or newer.
3. Mark `src/main/java` as Sources Root and `src/test/java` as Test Sources Root if IntelliJ does not detect them automatically.
4. Run `ie.ul.records.Main` with the project root as the working directory.

## Using the menu

This is the target behaviour; the options are not implemented yet (see the end of this file). At start-up, choose a role and give your ID. A student's ID must be their student ID: students only ever see their own records. Choosing a role is a demonstration, not a login.

| Option | What it does | Roles allowed |
|---|---|---|
| 1 | Add a student | ADMIN |
| 2 | Add a programme (undergraduate or postgraduate) | ADMIN |
| 3 | Add a module | ADMIN |
| 4 | Register a student on a programme | DEPARTMENT, ADMIN |
| 5 | Record a module result attempt | FACULTY, ADMIN |
| 6 | Semester QCA for one student | All (students: own only) |
| 7 | Cumulative QCA for one student | All (students: own only) |
| 8 | Transcript: programme and level, results by semester, semester and cumulative QCA | All (students: own only) |
| 9 | Students below the minimum standard, with the reason for each | DEPARTMENT, ADMIN |
| 10 | Find a student by ID | All (students: own only) |
| 11 | Find a programme by code | All |
| 12 | Find a module by code | All |
| 0 | Exit | All |

## Data files

The `data/` directory contains the CSV fixtures. Headers and field meanings are documented in `DESIGN.md`, section 5. `CsvReader.readAll` will return one map per data row, keyed by the header. Do not rename columns without updating the repositories, `DataFilesTest` and the documentation together. CSV values containing embedded line breaks are not supported.

The CLI's Add programme option will create programme metadata only. Curriculum mappings and QCA year weights are configured in `programme_modules.csv` and `programme_year_weights.csv`; add valid rows there before recording results or calculating QCA for a new programme.

## Academic rules and limitations

The first release targets undergraduate taught and taught postgraduate programmes. It implements only a representative subset of UL's 2026/27 regulations. It does not automate every programme-specific rule or replace an Examination Board. Read `DESIGN.md` and `ASSUMPTIONS.md` before interpreting a QCA or progression result.

## Current implementation status

The design is complete, but the implementation has not been written yet. Running the program shows the menu skeleton: every option prints a "not implemented yet" message. `./scripts/test.sh` checks only that each CSV file has its agreed header.

The menu table above describes the target behaviour. Each area owner implements their package as agreed in `docs/TEAM_AGREEMENT.md`; update this section as features start working.

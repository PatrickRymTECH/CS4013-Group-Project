# UL Student Records System (CS4013 Group 9)

A Java command-line student records system built by Group 9 for the CS4013 Software Development Project at the University of Limerick. It stores its data in CSV files and is based on the UL Student Records System project brief and the University of Limerick *Handbook of Academic Regulations and Procedures 2026/27*.

**Scope:** undergraduate taught programmes and taught postgraduate programmes. The system calculates QCA, produces transcripts and identifies students who do not meet the minimum performance standard. Award classification, progression recommendations, examination-board decisions and research programmes are out of scope.

## Team

| Name | Student ID | GitHub | Main areas |
|---|---|---|---|
| Patrick Rymarczyk | 25458876 | PatrickRymTECH | Access policy, student/programme/module services, Main and integration, docs and logs |
| Sharwin Vishal Shah | 25370766 | Sharwin23 | QCA, minimum-standard, transcript and registration services |
| Jo Eu Lim | 24407186 | joEuLim | Domain model and programme hierarchy, command-line interface, design docs and UML |
| Glade Sarash | 25426605 | forest-glade | CSV reader/writer and repositories, grade and result services, assumptions |

## Quick start

You need JDK 17 or newer.

| Task | macOS / Linux / Git Bash | Windows Command Prompt |
|---|---|---|
| Build | `./scripts/build.sh` | `scripts\build.bat` |
| Test | `./scripts/test.sh` | `scripts\test.bat` |
| Run | `./scripts/run.sh` | `scripts\run.bat` |
| Javadoc | `./scripts/javadoc.sh` | `scripts\javadoc.bat` |

Run commands from the project root.

## Project structure

```text
src/main/java/ie/ul/records/
    model/      domain objects, enums and programme hierarchy
    service/    validation, QCA, transcript, access and minimum-standard logic
    storage/    quoted CSV reader/writer and repositories
    ui/         role-selected command-line workflows
src/test/java/ie/ul/records/  parser, repository, QCA and access/standard tests
data/                         CSV reference data and test records
docs/                         design, CRC cards, assumptions and logs
scripts/                      build, run, test and Javadoc scripts
```

## Submission contents

| Deliverable (project brief) | Where |
|---|---|
| CRC cards | `docs/CRC_CARDS.md` |
| UML class diagram | `docs/uml/class-diagram.png` (source `docs/uml/class-diagram.mmd`) |
| Javadoc | `docs/javadoc/index.html` |
| Help file (how to run) | `docs/HELP.md` |
| Source code, one class per file | `src/main/java/ie/ul/records/`, tests in `src/test/java/ie/ul/records/` |
| CSV files with test data | `data/` |
| GitHub repository | <https://github.com/PatrickRymTECH/CS4013-Group-Project> |
| Contributions document | `docs/templates/CS4013TeamContributions2627.xlsx` |
| Generative AI declaration | `docs/genai-forms/` (Part A for the group; Part B and C for each member); working log in `docs/GENAI_LOG.md` |
| Assumptions and design | `docs/ASSUMPTIONS.md`, `docs/DESIGN.md` |

## Read the design first

- `docs/DESIGN.md` — requirements, architecture, domain model, academic rules and CSV contracts.
- `docs/CRC_CARDS.md` — class responsibilities and collaborators.
- `docs/ASSUMPTIONS.md` — handbook rules versus project assumptions and limitations.
- `docs/HELP.md` — setup and usage notes.
- `docs/uml/class-diagram.png` — UML class diagram (Mermaid source in `docs/uml/class-diagram.mmd`).

## Academic rules

The design uses the UL 2026/27 handbook as its regulatory source. In particular, it distinguishes academic grades from administrative statuses, models QCA as a quality-credit calculation (weighted by year for undergraduate programmes), and checks the minimum performance standard without recommending a progression outcome. The implementation covers a representative subset only; programme-specific rules and exceptional cases require manual review.

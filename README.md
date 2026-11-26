# UL Student Records System

A Java command-line student records system built by our group for the CS4013 Software Development Project at the University of Limerick. It stores its data in CSV files and is based on the UL Student Records System project brief and the University of Limerick *Handbook of Academic Regulations and Procedures 2026/27*.

**Scope:** undergraduate taught programmes and taught postgraduate programmes. The system calculates QCA, produces transcripts and identifies students who do not meet the minimum performance standard. Award classification, progression recommendations, examination-board decisions and research programmes are out of scope.

This is a university project, not an official UL system. It implements a documented subset of the handbook and must not be treated as a replacement for University records or Examination Board decisions.

## Current status

The system is implemented and runs from the command line: `./scripts/run.sh` (or `scripts\run.bat`) asks for a role and ID and then shows a 12-option menu. Every option works: adding students, programmes and modules; registering students; recording module results; semester and cumulative QCA; transcripts; the list of students below the minimum standard; and finding students, programmes and modules. Each option is checked against the user's role.

`./scripts/test.sh` runs the automated tests for the model, CSV storage, every service and the access rules (130 checks), using temporary copies of the data files so `data/` is never changed. See `docs/HELP.md` for how to use the menu.

## Team

| Name | Student ID | GitHub | Main areas |
|---|---|---|---|
| Patrick Rymarczyk | 25458876 | PatrickRymTECH | Access policy, student/programme/module services, Main and integration, docs and logs |
| Sharwin Vishal Shah | 25370766 | Sharwin23 | QCA, minimum-standard, transcript and registration services |
| Jo Eu Lim | 24407186 | joEuLim | Domain model and programme hierarchy, command-line interface, design docs and UML |
| Glade Sarash | 25426605 | forest-glade | CSV reader/writer and repositories, grade and result services, assumptions |

## Deadline and deliverables

**Submit one compressed file to Brightspace by 12:00 Monday 30 November 2026 (Week 13).** 10% penalty per day late; nothing is accepted after 12:00 Thursday of Week 13. Every member must attend the interview.

- [x] Source code, one class per file, with Javadoc comments
- [x] CSV files populated with test data (`data/`)
- [x] CRC cards (`docs/CRC_CARDS.md`)
- [x] UML class diagram (`docs/uml/`)
- [x] Javadoc output and help file (`docs/HELP.md`)
- [x] Tests
- [ ] **Contributions file** (group): `docs/templates/CS4013TeamContributions2627.xlsx`. Percentages per phase (Design, Documentation, Implementation, Testing) must each total 100%, plus the repo link and a meetings summary. A missing, incomplete or inaccurate file means an F for every member. Keep `docs/CONTRIBUTIONS.md` up to date as you go
- [ ] **Generative AI declaration** (`docs/templates/GroupProjectGenAIPolicyV1.pdf`): **Part A** group statement (max 1 page), **Part B** individual declaration and **Part C** significant prompt log (one each per member, written by that member). Keep `docs/GENAI_LOG.md` up to date as you go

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

## Read the design first

- `docs/DESIGN.md` — requirements, architecture, domain model, academic rules and CSV contracts.
- `docs/CRC_CARDS.md` — class responsibilities and collaborators.
- `docs/ASSUMPTIONS.md` — handbook rules versus project assumptions and limitations.
- `docs/HELP.md` — setup and usage notes.
- `docs/uml/class-diagram.png` — UML class diagram (Mermaid source in `docs/uml/class-diagram.mmd`).

## Academic rules

The design uses the UL 2026/27 handbook as its regulatory source. In particular, it distinguishes academic grades from administrative statuses, models QCA as a quality-credit calculation (weighted by year for undergraduate programmes), and checks the minimum performance standard without recommending a progression outcome. The implementation covers a representative subset only; programme-specific rules and exceptional cases require manual review.
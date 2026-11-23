# UL Student Records System

A Java command-line student records system built by our group for the CS4013 Software Development Project at the University of Limerick. It stores its data in CSV files and is based on the UL Student Records System project brief and the University of Limerick *Handbook of Academic Regulations and Procedures 2026/27*.

**Scope:** undergraduate taught programmes and taught postgraduate programmes. The system calculates QCA, produces transcripts and identifies students who do not meet the minimum performance standard. Award classification, progression recommendations, examination-board decisions and research programmes are out of scope.

This is a university project, not an official UL system. It implements a documented subset of the handbook and must not be treated as a replacement for University records or Examination Board decisions.

## Current status

The repository currently contains the project structure, a command-line menu skeleton, CSV sample data and a data-file smoke test. The design documents describe the target architecture; they do not claim that all listed features have already been implemented.

## Team

| Name | Student ID | GitHub | Main areas |
|---|---|---|---|
| Patrick Rymarczyk | 25458876 | PatrickRymTECH | Group organisation, work delegation, project structure and reporting, GitHub repo management |
| Sharwin Vishal Shah | 25370766 | | |
| Jo Eu Lim | 24407186 | joEuLim | |
| Glade Sarash | 25426605 | forest-glade | |

## Deadline and deliverables

**Submit one compressed file to Brightspace by 12:00 Monday 30 November 2026 (Week 13).** 10% penalty per day late; nothing is accepted after 12:00 Thursday of Week 13. Every member must attend the interview.

- [ ] Source code, one class per file, with Javadoc
- [ ] CSV files populated with test data (`data/`)
- [ ] CRC cards (`docs/CRC_CARDS.md`)
- [ ] UML class diagram (`docs/uml/`)
- [ ] Javadoc output and help file (`docs/HELP.md`)
- [ ] Tests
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
    model/      domain objects and academic grade definitions
    service/    validation, QCA, transcript and minimum-standard logic
    storage/    CSV readers, writers and repositories
    ui/         command-line menus and formatting
src/test/java/ie/ul/records/  tests
 data/                         CSV reference data and test records
 docs/                         design, CRC cards, assumptions and logs
 scripts/                      build, run, test and Javadoc scripts
```

## Read the design first

- `docs/DESIGN.md` — requirements, architecture, domain model, academic rules and CSV contracts.
- `docs/CRC_CARDS.md` — class responsibilities and collaborators.
- `docs/ASSUMPTIONS.md` — handbook rules versus project assumptions and limitations.
- `docs/HELP.md` — setup and usage notes.
- `docs/uml/class-diagram.mmd` — initial UML-style class diagram source.

## Academic rules

The design uses the UL 2026/27 handbook as its regulatory source. In particular, it distinguishes academic grades from administrative statuses, models QCA as a quality-credit calculation (weighted by year for undergraduate programmes), and checks the minimum performance standard without recommending a progression outcome. The implementation covers a representative subset only; programme-specific rules and exceptional cases require manual review.
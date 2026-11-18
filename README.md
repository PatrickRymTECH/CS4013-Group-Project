# UL Student Records System

A command line student records system written in Java for our CS4013 Object Oriented Programming Module. It stores module results in CSV files, calculates semester and overall QCA, generates student transcripts and identifies students who don't meet the minimum standard for progression, using object-oriented design principles throughout.

## Team

| Name | Student ID | GitHub | Main areas |
|---|---|---|---|
|Patrick Rymarczyk|25458876 |PatrickRymTECH |Group organistaion/ Work delegation/ Project structure and reporting/ Github repo management/|
|Sharwin Vishal Shah|25370766| | |
|Jo Eu Lim|24407186 |joEuLim | |
|Glade Sarash |25426605|forest-glade | |


## Quick start

You need a JDK (17 or newer) on your PATH.

| Task | macOS / Linux / Git Bash | Windows (cmd) |
|---|---|---|
| Build | `./scripts/build.sh` | `scripts\build.bat` |
| Run | `./scripts/run.sh` | `scripts\run.bat` |
| Test | `./scripts/test.sh` | `scripts\test.bat` |
| Javadoc | `./scripts/javadoc.sh` | `scripts\javadoc.bat` |

## Project layout

```
src/main/java/ie/ul/records/   application code (one class per file)
    model/      domain classes
    service/    QCA and progression rules
    storage/    CSV reading and writing
    ui/         command line helpers
src/test/java/ie/ul/records/   tests (run with scripts/test.sh)
data/                          CSV files, populated with test data
docs/                          CRC cards, UML, design notes, assumptions, logs
scripts/                       build, run, test and Javadoc scripts
.github/                       CI workflow, PR and issue templates
```


## Deliverables and deadline

**Submit one compressed file to Brightspace by 12:00 Monday 30 November 2026 (Week 13).** 10% penalty per day late; nothing is accepted after 12:00 Thursday of Week 13. Every member must attend the interview.

- [ ] Source code, one class per file, with Javadoc
- [ ] CSV files populated with test data (`data/`)
- [ ] CRC cards (`docs/CRC_CARDS.md`)
- [ ] UML class diagram (`docs/uml/`)
- [ ] Javadoc output and help file (`docs/HELP.md`)
- [ ] Tests
- [ ] **Contributions file** (group): `docs/templates/CS4013TeamContributions2627.xlsx`. Percentages per phase (Design, Documentation, Implementation, Testing) must each total 100%, plus the repo link and a meetings summary. A missing, incomplete or inaccurate file means an F for every member. Keep `docs/CONTRIBUTIONS.md` up to date as you go
- [ ] **Generative AI declaration** (`docs/templates/GroupProjectGenAIPolicyV1.pdf`): **Part A** group statement (max 1 page), **Part B** individual declaration and **Part C** significant prompt log (one each per member, written by that member). Keep `docs/GENAI_LOG.md` up to date as you go

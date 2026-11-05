# UL Student Records System

A command line student records system written in Java for our CS4013 Object Oriented Programming Module. It stores module results in CSV files, calculates semester and overall QCA, generates student transcripts and identifies students who don't meet the minimum standard for progression, using object-oriented design principles throughout.

## Team

| Name | Student ID | GitHub | Main areas |
|---|---|---|---|
|Patrick Rymarczyk|25458876 |PatrickRymTECH |Group organistaion/ Work delegation/ Project structure and reporting/ Github repo management/|
|Sharwin Vishal Shah| | | |
|Jo Eu Lim| |joEuLim | |
|Glade Sarash | |forest-glade | |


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

## Core features and owners

Fill in the owner and tick each box when the feature works and is merged.

| # | Feature | Owner | Done |
|---|---|---|---|
| 1 | Add student(s) | | [ ] |
| 2 | Add programme | | [ ] |
| 3 | Add module | | [ ] |
| 4 | Register student on programme | | [ ] |
| 5 | Record module results | | [ ] |
| 6 | Calculate semester QCA | | [ ] |
| 7 | Calculate overall QCA | | [ ] |
| 8 | Generate transcript | | [ ] |
| 9 | Identify progression status | | [ ] |

Optional extras from the brief: repeat decisions, compensation rules, link-in
modules, awards classification. Also required by the brief: students can view their
own transcript, faculty can look up transcripts and submit results, and
departments can hold exam boards.

## Deliverables checklist

Marks: Analysis and OO design 20, Implementation and functionality 50,
Documentation 10, Testing 10, Interview/demo 10.

- [ ] CRC cards, in `docs/CRC_CARDS.md` (export to Word if needed)
- [ ] UML class diagram, in `docs/uml/`
- [ ] Javadoc (run `scripts/javadoc.sh`) and a help file (`docs/HELP.md`)
- [ ] Source code, one class per file
- [ ] CSV files in `data/`, populated with test data for the demo
- [ ] GitHub repository with commit history spread across the whole project
- [ ] Contributions document (circulated on Brightspace) **A missing or inaccurate file means an F for every team member**
- [ ] Generative AI declaration (circulated on Brightspace). Keep `docs/GENAI_LOG.md` up to date as you go
- [ ] Group details added to the project group spreadsheet by its deadline **No entry means zero marks**
- [ ] One compressed file uploaded to Brightspace

## Key dates (from the brief, v1.0)

- Submission: **12:00 Monday, Week 13**. 10% penalty per day late.
- Nothing is accepted after **12:00 Thursday, Week 13**.
- Interviews run from the start of Week 13 to the end of the exam period. Every
  member does a code and documentation walkthrough, a demo, and answers OO questions.
  Missing the interview without evidence means 0.

## Working as a team

See `docs/TEAM_AGREEMENT.md`. The short version:

- Never push straight to `main`. Work on a branch, open a pull request, get one review.
- Commit small and often. The brief says a large volume of code committed in one
  commit, or just before submission, may be taken into account when marking.
- Use your own git identity (`git config user.name` and `user.email`) so commits are
  credited to you.

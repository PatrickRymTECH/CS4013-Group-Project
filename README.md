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


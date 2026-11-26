
# Team agreement

Team work delegation, distribution and contribution balance are documented in the team contributions Excel spreadsheet. Individual contribution percentages should only be entered once they have been agreed upon and accurately reflect the work completed by each member.

We have created a Discord server to keep in touch with each other and hold online meetings. This is convenient because all team members are familiar with using Discord.

We have agreed to use Git and commit and push our work to the repository so there is a clear record of project changes and contributions.

## Meetings

The team aims to meet twice a week, ideally with one in-person meeting and one online meeting. These are preferred arrangements rather than fixed requirements, and meeting frequency or format may vary depending on members' availability and project workload. Additional meetings may be arranged when necessary.

## Git rules

The following Git rules have been agreed upon.

- `main` should always build and pass `./scripts/test.sh`.
- Each member works on their own branch (for example `jo/model`, `glade/storage`, `sharwin/qca`, `patrick/services`) and merges into `main` through a pull request once the work builds and its tests pass.
- Another member reads and approves each pull request before it is merged.
- Merge `main` into your branch at least once a day to pick up teammates' work.
- Members should pull the latest changes before starting work and before pushing their own changes to reduce the risk of conflicts.
- Commit messages should start with a verb and clearly describe what changed. Examples:
  - `Add Module class with credit validation`
  - `Fix QCA rounding for 0-credit modules`
- Each member should commit at least a few times a week. Several small commits are preferable to one large commit.

## Meeting log

### 05/11/26, 19:00–21:00, online (Discord): First design meeting

**Attendees:** Patrick Rymarczyk, Sharwin Vishal Shah, Jo Eu Lim and Glade Sarash.

We went through `DESIGN.md` together and:

1. Agreed on the system actors and how each user would select their role through the CLI.
2. Discussed and agreed on the final class list and the approach to handling different programme types (Option A, B or C).
3. Started drafting CRC cards for the proposed classes, with each member contributing to the initial cards.
4. Assigned each member an area of responsibility: model, storage, service or UI. Each member would be responsible for developing and testing their assigned area and explaining their work during the interview.
5. Selected the additional features we intended to implement.
6. Created GitHub issues to organise the initial development tasks.

The meeting established the initial design direction and divided responsibilities between the team members.

### 14/11/26, 19:00–21:00, online (Discord): Project planning and coordination

**Attendees:** Patrick Rymarczyk, Sharwin Vishal Shah, Jo Eu Lim and Glade Sarash.

We discussed how we would organise the remaining work and bring the project towards completion.

At this stage, we had developed the main structure of the documentation. We had also reviewed the new GenAI policy and considered its implications for the project and its documentation.

During the previous week, all four members had been working on another project. With that project now submitted, everyone's schedules were clearer, allowing us to make the CS4013 project our main priority.

We agreed to resume development during the following week, focusing on the code, CRC cards, missing documentation sections and updates to the existing project files.

### 15/11/26, 19:00–22:00, online (Discord): Requirements analysis and initial design planning

**Attendees:** Patrick Rymarczyk, Sharwin Vishal Shah, Jo Eu Lim and Glade Sarash.

We reviewed the existing project structure alongside the CS4013 project brief and the UL 2026/27 Handbook to establish the requirements and constraints that would shape the system.

We identified the three main user groups and discussed the academic information the system would need to manage. We also considered the relevant academic regulations and the distinction between system-generated progression recommendations and formal decisions made by examination boards.

We discussed the overall system architecture and established that a layered design would be appropriate. We also agreed that the first release should focus on taught programmes, with unresolved academic-rule assumptions documented separately rather than treated as confirmed requirements.

Following this meeting, the original short `DESIGN.md` draft was expanded to document the system requirements, user roles, architecture, academic rules and proposed data structures. The CRC cards and assumptions documentation were also revised to provide a clearer foundation for the implementation stage.

### 18/11/26, 20:00–23:00, online (Discord): Further project development

**Attendees:** Patrick Rymarczyk, Sharwin Vishal Shah, Jo Eu Lim and Glade Sarash.

We continued developing and refining the system design, focusing on the scope of the project and the academic rules that would need to be represented.

We confirmed that the system would support undergraduate taught programmes and taught postgraduate programmes. We also reviewed the domain model and discussed how grades, QCA calculations, progression recommendations and award classifications should be represented.

We worked on clarifying the responsibilities of the different classes and how they would interact within the proposed architecture. We also considered the CSV data structures required to support the system and the assumptions that still needed to be documented.

The meeting helped establish a more detailed design that could guide implementation and testing. Following the meeting, the design documentation, CRC cards, UML diagram, help files and sample data structures were updated to reflect the agreed direction.

The project test script was also run successfully after the sample CSV schemas, fixtures and associated smoke test had been updated.

### 21/11/26, 13:00–15:00, online (Discord): Project rework and scope cut

**Attendees:** Patrick Rymarczyk, Sharwin Vishal Shah, Jo Eu Lim and Glade Sarash.

This meeting marked the end of the preparation and structure stage of the project, and we agreed to start coding on Monday. After a debrief, we decided that we were trying to accomplish more than we could realistically build ourselves. We agreed to cut the scope of the project and spend our time on fewer features done well, rather than many features done badly.

Changes agreed:

- **Removed:** award classification, progression recommendations and examination-board decisions.
- **Kept:** the minimum-standard check (cumulative QCA ≥ 2.00 plus all prescribed credits), which the brief requires.
- **Postgraduate programmes:** kept as a small subclass. `Programme` becomes abstract, with `UndergraduateProgramme` (QCA weighted by year) and `PostgraduateProgramme` (unweighted).

### 23/11/26, [HH:MM–HH:MM], [online (Discord) / in person]: Implementation kick-off and work split

**Attendees:** [Patrick Rymarczyk, Sharwin Vishal Shah, Jo Eu Lim and Glade Sarash.]

This meeting started the implementation stage. We reviewed a code draft that had been generated against the design and agreed to discard it, so that the implementation submitted would be built by the team from our own plan. We then went through the implementation decision sheet and assigned each member an area of the code.

Decisions:

1. **Area ownership.** Jo: the model package and then the command-line interface. Glade: the CSV storage layer and then the grade and result services. Sharwin: the QCA, progression, transcript and registration services. Patrick: the access policy, the student, programme and module services, `Main` and the final integration.
2. **Contracts.** Repositories expose `findAll()`, `findById(String)` and `save(T)`; `QcaService` exposes semester and cumulative QCA; `ProgressionService` returns a `StandardCheck` with reasons; every role check goes through `AccessPolicy`.
3. **QCA policy.** `BigDecimal` throughout, rounding once to two decimal places with `HALF_UP`, counting only the latest approved attempt per module.
4. **CSV policy.** Our own reader and writer with quoted fields, writing through a temporary file.
5. **Way of working.** Each member works on their own branch and merges through a pull request that another member reviews; `./scripts/test.sh` must pass before every push; AI use is recorded in `GENAI_LOG.md` as it happens.

This was the main coding push of the project, and most of the implementation was completed over the following days:

- **23/11:** Jo completed the model classes so that `ModelTest` passed. Glade updated the grade scale and recorded the implementation assumptions. Sharwin added the QCA, progression, transcript and registration services with their tests.
- **24/11:** Glade implemented the CSV reader, writer and seven repositories with their tests. Patrick added `AccessPolicy` and the student, programme and module services with their tests, and updated the Git rules for branching. Sharwin added the transcript and registration tests.
- **25/11:** Jo implemented the command-line interface. Glade added the grade and result services. Patrick integrated everything: `Main` now starts the CLI, menu option 5 records results, and the README and help file describe the working system. Sharwin reviewed the `QcaService` readability refactor.

By 25/11 all 12 menu options worked for each role and all 130 automated checks passed.

### 26/11/26, [HH:MM–HH:MM], [online (Discord) / in person]: Pre-submission review and clean-up

**Attendees:** [Patrick Rymarczyk, Sharwin Vishal Shah, Jo Eu Lim and Glade Sarash.]

With the code complete, we reviewed the whole project against the brief and the GenAI policy and agreed a plan for everything left before submission on 30/11.

Work completed:

1. **Code.** `StudentRepository`, `DepartmentRepository` and `ModuleRepository` now extend `AbstractCsvRepository`, which had been written but not used (Glade). The unused `CsvReader.readAllFile` was removed and CI now builds on JDK 17 to match the README (Patrick). All 130 checks still pass.
2. **Design documents.** The CRC cards, `DESIGN.md` and the UML diagram were checked against the code and corrected, and the UML was exported as a PNG (Jo).
3. **README and help file.** The team areas in the README now match who built what, and outdated "not implemented yet" text was removed from the help file (Patrick).
4. **GenAI log.** The group statement (Part A) was corrected to describe the AI-assisted implementation accurately, and missing entries were added.
5. **Javadoc.** The generated Javadoc is now committed with the project.

Agreed next steps:

- Each member fills in their own placeholders in `GENAI_LOG.md` and writes their own Part B reflection, without AI.
- Agree the contribution percentages at a meeting before the deadline and record them in the spreadsheet.
- Code freeze on Saturday 28/11; after that only documentation changes.
- Each member prepares to explain their own code for the interview.

## Implementation decisions adopted from the 23/11/26 decision sheet

The following implementation decisions were agreed at the 23/11/26 meeting from the team's decision sheet and recorded here by Jo Eu Lim.

### Area ownership

| Person| Classes| Tests|
|---|---|---|
| Jo Eu Lim| All of model: 6 enums, Student, Department, Module, Programme (abstract), UndergraduateProgramme, PostgraduateProgramme, ProgrammeModule, ProgrammeYearWeight, Registration, ModuleResult, GradeDefinition, QcaResult, StandardCheck, Transcript, UserContext. Then ui.CommandLineInterface| ModelTest|
| Glade Sarash | All of storage: CsvReader, CsvWriter, Repository, AbstractCsvRepository and 7 repositories. Then service.GradeService and service.ResultService| CsvParserTest, RepositoryTest, GradeServiceTest, ResultServiceTest|
| Sharwin Vishal Shah| service.QcaService, service.ProgressionService, service.TranscriptService, service.RegistrationService| QcaCalculatorTest, MinimumStandardTest, TranscriptServiceTest, RegistrationServiceTest|
| Patrick Rymarczyk| service.AccessPolicy, service.StudentService, service.ProgrammeService, service.ModuleService, Main; final integration run| AccessPolicyTest, RecordServicesTest, DataFilesTest |

Each owner writes, tests and explains the code for their own area. Record your actual work in the contributions spreadsheet and the development log as you go.

### Agreed implementation contracts

- `Programme` is abstract and provides `usesYearWeighting()` and `getLevelName()`.
- Each repository exposes `findAll()`, `findById(String)` and `save(T)`.
- `QcaService` exposes `semesterQca(String studentId, String academicYear, Semester semester)` and `cumulativeQca(String studentId)`.
- `ProgressionService` exposes `StandardCheck check(String studentId)` and `List<StandardCheck> studentsBelowStandard()`; `StandardCheck` carries the student ID and the reasons.
- `StudentService`, `ProgrammeService` and `ModuleService` expose `create(...)` and `find(String id)` for menu options 1–3 and 10–12.
- Every role check goes through `AccessPolicy`, never directly in the CLI.
- `TranscriptService` exposes `build(String studentId)`.
- `QcaService` also exposes two public static helpers: `calculate(...)`, which does the QCA arithmetic on lists passed in so tests need no files, and `latestAttempts(List<ModuleResult>)`, which keeps the highest attempt number (then the latest recorded time) for each programme and module. `ProgressionService` uses `latestAttempts` so both services apply the same attempt rule (A-03).
- The `DepartmentRepository` is included explicitly because `Department` and `departments.csv` are part of the project. `ProgrammeRepository` reads programme-module mappings and year weights.

### QCA policy

- Use `BigDecimal` for QPV, QCS, weighted totals and QCA.
- Keep intermediate arithmetic exact and round only the final QCA to two decimal places using `RoundingMode.HALF_UP`.
- Compare the rounded QCA with `2.00` using `compareTo`.
- Return a not-calculable result when the denominator is zero.
- Count approved results only. For QCA, select the latest approved attempt for each student/programme/module: highest attempt number, then latest recorded timestamp. Keep approved attempt history available to transcripts.
- `P` and `N` use `NON_QUALITY` treatment. Administrative grades are never silently converted to QPV 0.00; `REVIEW_REQUIRED` stops calculation.

### CSV policy

- Implement the team's own `CsvReader` and `CsvWriter`; do not add a CSV dependency.
- Support quoted commas, escaped double quotes and empty fields, including trailing empty fields.
- Read rows as maps keyed by header names and report malformed rows with the file and line number.
- Embedded line breaks inside quoted values are unsupported; the writer rejects them.
- Write through a temporary file and replace the target after the write succeeds.

### Rules for all owners

- One public class per file, with Javadoc on every public class and method.
- Pull before starting work and before pushing; commit several times a week under the member's own name.
- Add each new test class to `AllTests.java`; `./scripts/test.sh` must pass before every push.
- Record significant AI use in the relevant member's section of `GENAI_LOG.md` as it happens.

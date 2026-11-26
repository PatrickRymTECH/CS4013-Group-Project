# Generative AI log (working record)

## What the policy requires

| Part | Who | What |
|---|---|---|
| **A** Group AI Usage Statement | The team, once, **max one page** | AI tools used; purposes; project components influenced by AI; how outputs were verified |
| **B** Individual AI Usage Declaration | Each member | Tools; approximate frequency; tasks; reflection on how AI helped; outputs you rejected, corrected or modified |
| **C** Significant Prompt Log | Each member | Only prompts that **materially influenced** a design, implementation, testing or documentation decision |

Key rules from the policy:

- The project is designed for **AI Assessment Scale Level 3: AI assists specific tasks, the student evaluates and modifies.**
- Do not submit AI-generated work you do not understand, or present it as solely your own.
- Do not fabricate evidence (test results, meeting records, development activity) with AI.
- **Do not use AI to write your individual reflection.** Part B's reflection must be yours.
- Routine syntax, API or minor-debugging prompts do not need logging.
- Everything must be explainable in the interview.

## Part A working notes (group)

Agree these as a team before copying them into the official form. Other members add their own tools and uses.

| Item | Notes |
|---|---|
| AI tools used | Claude (Anthropic), ChatGPT (OpenAI) and GitHub Copilot |
| Main purposes of use | Resolving a version conflict and generating the initial project scaffold; restructuring the GenAI and contributions logs around the GenAI policy; reviewing and reducing the project scope; updating the CSV header test to match the reduced data model; applying the agreed implementation decisions to the design documents and team agreement; aligning the menu skeleton, help file and Javadoc scripts with those decisions; implementing the service layer, command-line interface and model classes from the agreed contracts; writing unit tests; integration, and a readability refactor of `QcaService`; keeping the design documents, CRC cards and UML consistent with the code; reviewing the whole project before submission. |
| Components influenced by AI | **Scaffold and tooling:** repo scaffold (folder layout, build/test/Javadoc scripts, CI workflow, docs templates, CSV headers and sample data, `Main.java` menu skeleton) and the test code `DataFilesTest.java` and `AllTests.java` (Claude, Patrick). **Documentation:** structure of `GENAI_LOG.md` and `CONTRIBUTIONS.md`; scope reduction across `DESIGN.md`, `CRC_CARDS.md`, `ASSUMPTIONS.md`, `uml/class-diagram.mmd`, `README.md` and `programmes.csv` (Claude, Patrick); implementation decisions in `TEAM_AGREEMENT.md` and the matching updates to `DESIGN.md`, `CRC_CARDS.md` and the UML diagram (ChatGPT, Jo); the menu and role table in `HELP.md` and the Javadoc scripts (Claude, Patrick); CRC, DESIGN and UML synced with the code (Claude, Jo); README and HELP updated to describe the finished system (Claude, Patrick). **Model:** constructor validation and programme subclass behaviour (GitHub Copilot, Jo). **Storage, grade and result services:** `GradeService`, `ResultService`, their tests and two storage fixes (ChatGPT, Glade); refactor of three repositories onto a shared base class (Claude, Glade). **Access policy and record services:** `AccessPolicy`, the student, programme and module services and their tests, `Main` integration and menu option 5 (Claude, Patrick). **QCA, progression, transcript and registration services** and their tests, plus a later readability refactor of `QcaService` (Claude, Sharwin and Patrick). **CLI:** `CommandLineInterface` (ChatGPT, Jo). An earlier code draft (23/11) was discarded. The implementation that was submitted was written with AI assistance as recorded per member below, then reviewed, tested and modified by the team. |
| How AI outputs were verified | Every AI-produced file was read and checked against our own earlier work, the CS4013 project brief and the UL 2026/27 handbook. Formatting and content errors were corrected by hand. The project was built and run in IntelliJ. `./scripts/test.sh` (130 automated checks) was run after changes and had to pass, and the Javadoc build had to finish with no warnings. Every menu option was run as each of the four roles, and QCA values were checked by hand against the worked examples (3.30, 1.30, 3.20). Outputs were modified or rejected where they did not match our design, for example the discarded code draft and the reverted scaffold changes. |

## Significant AI-assisted contributions (individual, one table per member)

**Member:** Patrick Rymarczyk

| Artefact | Nature of AI assistance | Changes made by student | Validation method |
|---|---|---|---|
| Project scaffold (`scripts/`, `.github/`, `data/`, `Main.java`) | Generated while resolving a conflict between two local versions | Restored my own templates and structure where Claude had changed them; fixed the Markdown formatting by hand | Checked every file; built and ran the project in IntelliJ |
| `docs/GENAI_LOG.md`, `docs/CONTRIBUTIONS.md` | Restructured around Parts A, B and C of the GenAI policy | Reviewed the structure; team to edit before the interview | Compared against the policy PDF |
| `DESIGN.md`, `CRC_CARDS.md`, `ASSUMPTIONS.md`, `uml/class-diagram.mmd`, `README.md`, `data/programmes.csv` | Removed award classification, progression recommendations and board decisions; made `Programme` abstract with undergraduate and postgraduate subclasses | I decided the scope cut; chose to keep postgraduate programmes as a subclass | Read each file to check no award/board references remained and the design still covers the brief's core features |
| `src/test/java/ie/ul/records/DataFilesTest.java` and `AllTests.java` | Created by Claude: Claude wrote both test classes on 05/11 (the CSV header smoke test and the runner that `scripts/test.sh` calls), and rewrote `DataFilesTest.java` on 23/11 for the reduced data model (nine files) | Removed `progression_reviews.csv` from the data folder | Ran `./scripts/test.sh`: all nine header checks passed |
| `service/AccessPolicy.java`, `StudentService.java`, `ProgrammeService.java`, `ModuleService.java`, `AccessPolicyTest.java`, `RecordServicesTest.java` | Written by Claude from the contracts in the implementation plan | *(Patrick: changes made)* | All tests pass; Javadoc builds |
| `Main.java`, menu option 5 in `CommandLineInterface`, README/HELP status text, `QcaService` refactor | Written by Claude: starting the CLI from `Main`, recording results through `ResultService`, splitting `QcaService.calculate` into named steps | *(Patrick: what you changed)* | `./scripts/test.sh` output identical before and after the refactor (130 checks); every menu option run as each role |
| Pre-submission review (26/11): `CsvReader.java`, `.github/workflows/ci.yml`, `README.md`, `docs/HELP.md`, `GENAI_LOG.md`, `CONTRIBUTIONS.md`, `TEAM_AGREEMENT.md` | Claude reviewed the whole project and listed what was left; removed the unused `CsvReader.readAllFile`, set CI to JDK 17, corrected the README team areas and HELP wording, and drafted the log and meeting entries from my account | Removed the README disclaimer and the deadline/deliverables section myself; filled in the meeting details | `./scripts/test.sh` passed (130 checks); CI green; read each document against the finished system |


**Member:** Sharwin Vishal Shah — *drafted from the work done with Claude; Sharwin to check and edit*

| Artefact | Nature of AI assistance | Changes made by student | Validation method |
|---|---|---|---|
| `service/QcaService.java`, `ProgressionService.java`, `TranscriptService.java`, `RegistrationService.java`, `QcaCalculatorTest.java`, `MinimumStandardTest.java` | Written by Claude from the implementation plan and the model and storage classes in the repository | *(Sharwin: changes made)* | Claude ran `QcaCalculatorTest` (all checks passed) and ran `MinimumStandardTest` against temporary stand-in repositories, because the storage classes were unfinished; *(Sharwin: add how you ran `./scripts/test.sh` and reviewed the code)* |
| `TranscriptServiceTest.java`, `RegistrationServiceTest.java`, contract entries for `QcaService.calculate` and `latestAttempts` in `TEAM_AGREEMENT.md` | Tests written by Claude from the checklist in the implementation plan; contract wording drafted by Claude | *(Sharwin: changes made)* | Claude ran both tests against the same stand-in repositories and confirmed `data/` was unchanged; *(Sharwin: add your own checks)* |

**Member:** Jo Eu Lim — *drafted from Jo's account of the work; Jo to check and edit*

| Artefact | Nature of AI assistance | Changes made by student | Validation method |
|---|---|---|---|
| `TEAM_AGREEMENT.md` (implementation decisions), `DESIGN.md`, `CRC_CARDS.md`, `uml/class-diagram.mmd` | ChatGPT applied the 23/11 decision sheet: area owners, method contracts, QCA and CSV policies, and the matching design updates | *(Jo: what you changed or corrected)* | *(Jo: how you checked it)* |
| `src/main/java/ie/ul/records/model/` | Copilot completed the constructor validation, programme subclass behaviour, `getQualityHours()` and `meetsMinimumStandard()` | *(Jo: changes made)* | *(Jo: e.g. `ModelTest` and `./scripts/test.sh` pass)* |
| `ui/CommandLineInterface.java` | ChatGPT generated the implementation from the CLI specification: role selection, `AccessPolicy` checks, menu options 1–4 and 6–12; result recording (option 5) left until `ResultService` is merged | After review: imports tidied (no fully qualified names), menu text fixed, unused import removed, class Javadoc expanded | `./scripts/test.sh` passed; every menu option run as each role, with expected QCA values 3.30, 1.30 and 3.20 |
| `CRC_CARDS.md`, `DESIGN.md`, `docs/uml/` (26/11) | Claude (prompted by Patrick) checked the CRC cards, DESIGN and UML against the code, corrected them and exported the UML as a PNG | *(Jo: what you checked or changed before committing)* | Collaborators compared with each class's fields and constructors; `./scripts/test.sh` passed |

**Member:** Glade Sarash — *drafted from Glade's account of the work; Glade to check and edit*

| Artefact | Nature of AI assistance | Changes made by student | Validation method |
|---|---|---|---|
| `service/GradeService.java`, `service/ResultService.java`, `GradeServiceTest.java`, `ResultServiceTest.java`, blank-line and error-message fixes in `CsvReader` and `AbstractCsvRepository`, assumption A-17 | ChatGPT generated the services, tests and storage fixes from the implementation brief | Kept `ResultService` to the agreed essential checks (no capped-repeat check); only the new files and fixes were merged into the current project, the rest of ChatGPT's copy was not used | `./scripts/test.sh` passed, including `GradeServiceTest` and `ResultServiceTest`; tests use temporary files so `data/` is unchanged |
| `StudentRepository`, `DepartmentRepository`, `ModuleRepository` (26/11) | Claude (prompted by Patrick) moved the three repositories onto the existing `AbstractCsvRepository` base class | *(Glade: what you checked or changed before committing)* | `./scripts/test.sh` passed (130 checks, `RepositoryTest` unchanged); menu options 3, 10 and 12 checked |

## Part C prompt log (individual)

Only prompts that materially influenced a decision.

**Member:** Patrick Rymarczyk

| Date | Prompt | How output was used | Modifications made | Outcome (Accepted / Partially accepted / Rejected) |
|---|---|---|---|---|
| 05/11/26 | Asked Claude to resolve the conflict between the versions pushed from IntelliJ on my laptop and my PC | Used the combined project structure, including the test code: Claude created `DataFilesTest.java` and `AllTests.java` | Reverted Claude's changes to my own templates and structure; fixed the Markdown formatting on GitHub | Partially accepted |
| 17/11/26 | Asked Claude to update `GENAI_LOG.md` and `CONTRIBUTIONS.md` to follow the new GenAI policy | Used the restructured logs | Team to review and edit before the interview | Partially accepted |
| 23/11/26 | Told Claude I thought we were being too ambitious and asked whether we lose anything by dropping postgraduate programmes, award classifications and progression recommendations | Dropped awards, progression recommendations and board decisions; updated the design docs, UML, README and CSV | Kept postgraduate programmes as a subclass after Claude pointed out it shows inheritance for the design marks | Partially accepted |
| 23/11/26 | Asked Claude to update `DataFilesTest` for the reduced CSV files | Claude rewrote `DataFilesTest.java`; used it as written | Deleted `progression_reviews.csv` | Accepted |
| 23/11/26 | Asked Claude to review a code draft against the agreed design, then to discard the draft so the team writes the implementation | Kept only documentation changes: the menu and role table in `HELP.md`, find options 10–12 in the `Main.java` skeleton, extra contract lines in `TEAM_AGREEMENT.md`, and Javadoc scripts set to public/protected members | All draft code discarded | Partially accepted |
| 24/11/26 | Asked Claude to write my assigned service classes (`AccessPolicy` and the student, programme and module services) and their tests, so the CLI could be built | Used as written, then studied to be able to explain them | *(Patrick: any changes you make)* | Accepted |
| 25/11/26 | Asked Claude to finish integration: start the CLI from `Main`, wire option 5, update README/HELP | Used as written | *(Patrick: what you changed)* | Accepted |
| 25/11/26 | Asked Claude to split `QcaService.calculate` into named steps without changing behaviour | Used; Sharwin reviewed the PR | *(Patrick: what you changed)* | Accepted |
| 26/11/26 | Uploaded the project and asked Claude what was left before submission and what needed checking, as a step-by-step roadmap | Used the roadmap to plan and split the remaining work | Chose which fixes to do and who owns each | Accepted |
| 26/11/26 | Asked Claude to make the code fixes from the roadmap: the three repositories onto `AbstractCsvRepository` (for Glade), removing `readAllFile` and CI on JDK 17 | Passed the repository refactor to Glade to review and commit; committed the tidy-up myself | None | Accepted |
| 26/11/26 | Asked Claude to correct the CRC cards, DESIGN and UML against the code (for Jo) and to fix the README team areas and HELP wording | Passed the design docs to Jo to review and commit; committed the README and HELP | Removed the README disclaimer and deliverables section myself | Partially accepted |
| 26/11/26 | Asked Claude to merge my edited GenAI log with the outstanding changes and to write up the 23/11 and 26/11 meetings from my account | Used the merged log and meeting entries | Filled in the meeting times, format and attendees | Partially accepted |

**Member:** Sharwin Vishal Shah — *drafted from the work done with Claude; Sharwin to check and edit*

| Date | Prompt | How output was used | Modifications made | Outcome |
|---|---|---|---|---|
| 23/11/26 | Uploaded the project and the implementation plan, asked Claude to read everything, then asked it to write my part: `QcaService`, `ProgressionService`, `TranscriptService`, `RegistrationService`, `QcaCalculatorTest` and `MinimumStandardTest` | Used the classes and tests as written | *(Sharwin: what you changed or rejected)* | *(Sharwin: Accepted / Partially accepted)* |
| 24/11/26 | Asked Claude to add `TranscriptServiceTest` and `RegistrationServiceTest`, record `QcaService.latestAttempts` in the contracts, and add my rows to the contributions and GenAI logs | Used both test classes as written; used the drafted log rows and contract wording | *(Sharwin: what you changed or rejected)* | *(Sharwin: Accepted / Partially accepted)* |

**Member:** Jo Eu Lim — *drafted from Jo's account of the work; Jo to check and edit*

| Date | Prompt | How output was used | Modifications made | Outcome |
|---|---|---|---|---|
| 23/11/26 | Asked ChatGPT to apply the implementation decision sheet to the project: area owners, repository contracts, QCA rounding, repeat-attempt selection and CSV parsing | Used its updates to the team agreement and design documents | Discarded the code it generated; none is in the submission | Partially accepted |
| 23/11/26 | Asked GitHub Copilot to fix the failing `build-and-test` job caused by unfinished model classes | Used its completed model implementations to make `ModelTest` pass | *(Jo: what you changed or rejected)* | *(Jo: Accepted / Partially accepted)* |
| 25/11/26 | Asked ChatGPT to implement `CommandLineInterface` from the CLI specification | Used it as the CLI for options 1–4 and 6–12 | Imports tidied, menu text fixed, unused import removed, class Javadoc expanded | Partially accepted |

**Member:** Glade Sarash — *drafted from Glade's account of the work; Glade to check and edit*

| Date | Prompt | How output was used | Modifications made | Outcome |
|---|---|---|---|---|
| 25/11/26 | Asked ChatGPT to implement `GradeService`, a lean `ResultService`, their tests and two storage fixes from the implementation brief | Used the services, tests and fixes | Merged only the new files and fixes into the current project; its handoff note was not committed | Partially accepted |

## Part B working notes (individual: write your own, do not use AI for the reflection)

**Patrick Rymarczyk**

- Tools used: Claude
- Approximate frequency: about 11 working sessions between 05/11 and 26/11, most of them in the final week (see the running log)
- Tasks supported by AI: resolving a version conflict and the project scaffold; restructuring the GenAI and contributions logs; reviewing and reducing the project scope; updating the CSV header test; writing the access policy and the student, programme and module services with their tests; integration of `Main` and the CLI; a readability refactor of `QcaService`.
- How AI improved my work: What AI helped me with the most was organizing everything after it got messy; this project features extensive documentation, and updating one thing often meant update 5 others. Most of my commits check whether a change I made has rendered older stuff redundant or misleading/irrelevant. This saved me hours going through every doc and looking for a tiny detail to fix.

AI has also greatly helped me with parts of the implementation, with the entire project designed before I started coding. We ran into a few scope issues, and the mention of this helped all of us. However, personally, my policy access and related classes had caused me many issues; I didn't understand how to implement what we designed. After using Claude, I began understanding more and improving my code with skills I previously didn't have
- Outputs I modified or rejected: I mixed and fixed a lot of what Claude gave me, basically everything, as I was never fully happy with what was given to me. I spent a lot of time fixing and removing things Claude did. Mainly in the implementation section and the logs. As when I asked it to, for example, reformat rows, it would often go on its own and add writing or sentences even though I never asked it to

**Sharwin Vishal Shah**

- Tools used: Claude
- Approximate frequency: two sessions, on 23/11 and 24/11
- Tasks supported by AI: writing `QcaService`, `ProgressionService`, `TranscriptService`, `RegistrationService` and their four test classes; drafting my rows in the contributions and GenAI logs
- How AI improved my work:
- Outputs I modified or rejected:

**Jo Eu Lim**

- Tools used: ChatGPT, GitHub Copilot
- Approximate frequency: three sessions between 23/11 and 25/11
- Tasks supported by AI: applying the implementation decision sheet to the team agreement and design documents (ChatGPT); completing the model classes so that `ModelTest` passed (Copilot); implementing the command-line interface (ChatGPT); reviewing and committing the design-document corrections Patrick prepared with Claude
- How AI improved my work:
- Outputs I modified or rejected:

**Glade Sarash**

- Tools used: ChatGPT
- Approximate frequency: one main session on 25/11
- Tasks supported by AI: implementing `GradeService`, `ResultService`, their tests and two storage fixes (ChatGPT); reviewing and committing the repository refactor Patrick prepared with Claude
- How AI improved my work:
- Outputs I modified or rejected:

## Running log (every use as it happens)

| Date | Team member | Tool | What I asked for | What I used or changed | How I checked it |
|---|---|---|---|---|---|
| 05/11/26|Patrick Rymarczyk | Claude | Solve a very inconvenient conflict between versions pushed from IntelliJ on my laptop and on my pc |I used the combined structure of the two, However claude decied to implement some of its own changed to my own templates and structre I initially created which was very annoying to go over everything and fix what i already had done. |I checked that the structre runs on IntelliJ and every part of the our desired project layout was included and nothing was leftout between the two version, claude messed up a lot of the markdown files, I had to fix most of the formatting whithin them directly on github, i check every single file in the repo very clearly and mainly just implemented what i had already done in the first version( the version i combined with the repo)|
| 05/11/26 | Patrick Rymarczyk | Claude | Claude created the test Java files as part of the scaffold: `DataFilesTest.java` (checks each CSV file in `data/` exists and has the agreed header) and `AllTests.java` (runs every test class and fails the build if any fail) | Used both test files as Claude wrote them; `scripts/test.sh` runs `AllTests` | Ran the tests in IntelliJ and with `./scripts/test.sh` |
| 17/11/26|Patrick Rymarczyk | Claude | I ask claude to update the GENAI_LOG and CONTRIBUTIONs with the new genai policy given to us and update them according to the policy |I used the updated versions of the GENAI_LOG and CONTRIBUTIONS files and committed them | Everyone should read and change parts of it before the interview |
| 23/11/26 | Patrick Rymarczyk | Claude | Asked whether we lose anything by dropping postgraduate programmes, award classifications and progression recommendations, then asked Claude to update the project to the reduced scope | Removed award classification, progression recommendations and board decisions from `DESIGN.md`, `CRC_CARDS.md`, `ASSUMPTIONS.md`, the UML diagram and `README.md`; simplified `programmes.csv`; deleted `progression_reviews.csv`; kept postgraduate programmes as a subclass of an abstract `Programme` | Read each changed file to check no award or board references remained and the design still covers the brief's core features |
| 23/11/26 | Patrick Rymarczyk | Claude | Asked Claude to update `DataFilesTest` (run by `AllTests`) for the reduced set of CSV files | Claude rewrote `DataFilesTest.java` with the expected headers for the nine remaining CSV files; used it as written | Ran `./scripts/test.sh`: build OK, all nine header checks passed, "All tests passed" |
| 23/11/26 | Jo Eu Lim | ChatGPT | Asked ChatGPT to apply the implementation decision sheet to the project | Used its updates to `TEAM_AGREEMENT.md`, `DESIGN.md`, `CRC_CARDS.md` and the UML diagram; discarded the generated code, none of which is in the submission | *(Jo: how you checked it)* |
| 23/11/26 | Patrick Rymarczyk | Claude | Asked Claude to review a code draft against the agreed design, then to discard the draft so the team writes the implementation | Kept only documentation changes: menu and role table in `HELP.md`, find options 10–12 in the `Main.java` skeleton, extra contract lines in `TEAM_AGREEMENT.md`, Javadoc scripts set to public/protected | Ran `./scripts/test.sh`: build OK, all nine CSV header checks passed; checked no draft code remains |
| 23/11/26 | Jo Eu Lim | GitHub Copilot | Asked Copilot to fix the failing `build-and-test` job on the model branch, where `ModelTest` failed because the model classes were unfinished | Copilot completed the model classes: constructor validation (blank text, null enums, invalid numbers, missing objects), undergraduate year weighting and level names, `QcaResult.getQualityHours()`, `StandardCheck.meetsMinimumStandard()`, defensive copying of lists and maps, blank uncapped grades stored as null, QPV required for QUALITY grades | *(Jo: e.g. read every change, checked `ModelTest` was not edited, ran `./scripts/test.sh`)* |
| 23/11/26 | Sharwin Vishal Shah | Claude | Uploaded the project and implementation plan and asked Claude to write my part: `QcaService`, `ProgressionService`, `TranscriptService`, `RegistrationService`, `QcaCalculatorTest` and `MinimumStandardTest` | Used the classes and tests as written *(Sharwin: confirm, and add anything you changed)* | Claude ran `QcaCalculatorTest` (all passed) and `MinimumStandardTest` against temporary stand-in repositories; *(Sharwin: add how you ran `./scripts/test.sh` and reviewed the code)* |
| 24/11/26 | Patrick Rymarczyk | Claude | Asked Claude to write my assigned classes so Jo could progress: `AccessPolicy`, `StudentService`, `ProgrammeService`, `ModuleService` and their tests | Used the classes and tests as written | Ran `./scripts/test.sh` (all tests passed, `data/` unchanged) and `./scripts/javadoc.sh`; *(Patrick: add how you reviewed and what you changed once you have worked through the code)* |
| 24/11/26 | Sharwin Vishal Shah | Claude | Asked Claude to add `TranscriptServiceTest` and `RegistrationServiceTest`, document `QcaService.latestAttempts` in the contracts, and draft my rows in the contributions and GenAI logs | Used the two test classes, the contract wording and the drafted rows *(Sharwin: confirm, and add anything you changed)* | Claude ran both new tests against the stand-in repositories and checked `data/` was unchanged; *(Sharwin: add your own checks)* |
| 25/11/26 | Jo Eu Lim | ChatGPT | Asked ChatGPT to implement `CommandLineInterface` from the CLI specification (role selection, access checks, the 12 menu options) | Used its implementation of options 1–4 and 6–12; option 5 left until `ResultService` is merged; tidied imports and menu text after review | Ran `./scripts/test.sh` (all tests passed) and every menu option as each role; checked QCA 3.30, 1.30 and 3.20 and the below-standard list |
| 25/11/26 | Glade Sarash | ChatGPT | Asked ChatGPT to implement `GradeService`, a lean `ResultService` (no capped-repeat check), `GradeServiceTest`, `ResultServiceTest` and the storage fixes from the implementation brief | Used the two services, both tests, the blank-line and error-message fixes and assumption A-17; its handoff note was not committed | Ran `./scripts/test.sh`: all tests passed, including the grade and result tests; `data/` unchanged |
| 25/11/26 | Patrick Rymarczyk | Claude | Asked Claude to finish integration: start the CLI from `Main`, wire menu option 5 to `ResultService`, update the README and help status sections, and sort the development log | Used the new `Main`, option 5 and the status text as written | Ran `./scripts/test.sh` (all tests passed) and every menu option as each role, including recording a result; `data/` restored afterwards |
| 25/11/26 | Patrick Rymarczyk | Claude | Asked Claude to split `QcaService.calculate` into small, named steps so it is easier to explain, without changing what it calculates | Used the refactored `QcaService` as written; Sharwin reviews it before merging | Compared the full `./scripts/test.sh` output before and after (identical, 130 checks passed) and checked QCA 3.30, 1.30 and 3.20 in the menu |
| 26/11/26 | Patrick Rymarczyk | Claude | Uploaded the project and asked what was left before submission and what needed checking, as a step-by-step roadmap | Used the roadmap to plan the remaining work and split it between the team | Checked each issue against the code and documents myself |
| 26/11/26 | Patrick Rymarczyk | Claude | Asked Claude to move `StudentRepository`, `DepartmentRepository` and `ModuleRepository` onto the unused `AbstractCsvRepository` (for Glade), remove `CsvReader.readAllFile` and run CI on JDK 17 | Glade reviewed and committed the repository refactor; I committed the tidy-up | `./scripts/test.sh` passed (130 checks); CI green |
| 26/11/26 | Patrick Rymarczyk | Claude | Asked Claude to check the CRC cards, DESIGN and UML against the code and correct them (for Jo), and to fix the README team areas and HELP wording | Jo reviewed and committed the design documents and the UML PNG; I committed the README and HELP, after removing the disclaimer and deliverables section myself | Compared CRC collaborators with each class's fields and constructors; read the README and HELP against the finished system |
| 26/11/26 | Patrick Rymarczyk | Claude | Asked Claude to merge my edited GenAI log with the outstanding changes and write up the 23/11 and 26/11 meetings from my account | Used the merged log, development-log rows and meeting entries | Filled in the meeting details myself; read every entry against what happened |

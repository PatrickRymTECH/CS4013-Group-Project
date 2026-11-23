# Class Responsibility Collaboration (CRC) cards

These cards describe the agreed target design for this release: undergraduate taught and taught postgraduate programmes, without award classification or progression recommendations. They are design artefacts; a card does not imply that the Java class has already been implemented.

## Domain model

### Student
**Superclass / interfaces:** none

| Responsibilities | Collaborators |
|---|---|
| Hold student ID, first name and last name; validate required identity fields; expose read-only accessors | Registration, Transcript, StudentRepository |

### Department
**Superclass / interfaces:** none

| Responsibilities | Collaborators |
|---|---|
| Hold department code and name; identify the academic unit responsible for programmes/modules | Programme, Module, DepartmentRepository |

### Programme
**Superclass / interfaces:** abstract class; superclass of `UndergraduateProgramme` and `PostgraduateProgramme`

| Responsibilities | Collaborators |
|---|---|
| Hold programme code, title, duration and department; expose its curriculum and year-weight configuration; declare abstract `usesYearWeighting()` and `getLevelName()` | ProgrammeModule, ProgrammeYearWeight, Department, ProgrammeRepository, QcaService |

### UndergraduateProgramme
**Superclass / interfaces:** extends `Programme`

| Responsibilities | Collaborators |
|---|---|
| Report that cumulative QCA uses the configured year weights; report its level as "Undergraduate" | QcaService, TranscriptService |

### PostgraduateProgramme
**Superclass / interfaces:** extends `Programme`

| Responsibilities | Collaborators |
|---|---|
| Report that cumulative QCA is unweighted; report its level as "Postgraduate" | QcaService, TranscriptService |

### ProgrammeModule
**Superclass / interfaces:** none

| Responsibilities | Collaborators |
|---|---|
| Represent one module's place in a programme, including part, year, semester, required status, component type and QCA treatment | Programme, Module, ProgrammeService, QcaService |

### ProgrammeYearWeight
**Superclass / interfaces:** none

| Responsibilities | Collaborators |
|---|---|
| Store the positive QCA weight for one programme part and year | Programme, QcaService |

### Module
**Superclass / interfaces:** none

| Responsibilities | Collaborators |
|---|---|
| Hold module code, title, credit value, department and assessment type | ProgrammeModule, ModuleResult, ModuleRepository |

### Registration
**Superclass / interfaces:** none

| Responsibilities | Collaborators |
|---|---|
| Link a student to a programme for an academic year, part and year of study; record registration status | Student, Programme, RegistrationService, RegistrationRepository |

### ModuleResult
**Superclass / interfaces:** none

| Responsibilities | Collaborators |
|---|---|
| Represent one attempt at one module; retain academic year, semester, programme year, participation type, grade code, optional uncapped grade for capped repeats, approval state and audit metadata | Student, Programme, Module, GradeDefinition, ResultService, QcaService, TranscriptService |

### GradeDefinition
**Superclass / interfaces:** none

| Responsibilities | Collaborators |
|---|---|
| Define a grade/status code, category, optional QPV, credit award, compensation, deficiency and QCA treatment | GradeService, ModuleResult, GradeDefinitionRepository, QcaService |

### UserContext / UserRole
**Superclass / interfaces:** `UserRole` is an enum

| Responsibilities | Collaborators |
|---|---|
| Represent the active operator role and identifier; distinguish STUDENT, FACULTY, DEPARTMENT and optional ADMIN | AccessPolicy, CommandLineInterface |

### QcaResult
**Superclass / interfaces:** none

| Responsibilities | Collaborators |
|---|---|
| Carry the calculated QCA, quality credit score, quality hours, non-quality hours and calculation notes; represent no-data safely | QcaService, TranscriptService, ProgressionService |

### StandardCheck
**Superclass / interfaces:** none

| Responsibilities | Collaborators |
|---|---|
| Hold the result of the minimum-standard check: whether QCA is at least 2.00, whether all prescribed credits are achieved, and the deficient modules | ProgressionService, QcaResult, ModuleResult |

### Transcript
**Superclass / interfaces:** none

| Responsibilities | Collaborators |
|---|---|
| Present a student's approved result history, semester/cumulative QCA and clear grade/status descriptions | TranscriptService, Student, Registration, ModuleResult, QcaResult |

## Service layer

### StudentService
**Superclass / interfaces:** none

| Responsibilities | Collaborators |
|---|---|
| Create, validate and retrieve student records | Student, StudentRepository |

### ProgrammeService
**Superclass / interfaces:** none

| Responsibilities | Collaborators |
|---|---|
| Create programmes; validate curriculum mappings, year structure and configured weights | Programme, ProgrammeModule, ProgrammeYearWeight, ProgrammeRepository, ModuleRepository |

### ModuleService
**Superclass / interfaces:** none

| Responsibilities | Collaborators |
|---|---|
| Create and retrieve module catalogue entries; validate positive credit values | Module, ModuleRepository |

### RegistrationService
**Superclass / interfaces:** none

| Responsibilities | Collaborators |
|---|---|
| Register students; validate student/programme references and programme year | Registration, StudentRepository, ProgrammeRepository, RegistrationRepository |

### ResultService
**Superclass / interfaces:** none

| Responsibilities | Collaborators |
|---|---|
| Validate and record results; retain every attempt; check programme membership, curriculum mapping and grade compatibility | ModuleResult, GradeService, RegistrationRepository, ProgrammeRepository, ResultRepository |

### GradeService
**Superclass / interfaces:** none

| Responsibilities | Collaborators |
|---|---|
| Resolve grade codes; distinguish academic grades from administrative statuses; validate grade and participation compatibility, including capped repeats | GradeDefinition, GradeDefinitionRepository, ResultService |

### QcaService
**Superclass / interfaces:** none

| Responsibilities | Collaborators |
|---|---|
| Calculate semester and cumulative QCA; apply quality vs non-quality treatment; apply year weights only when `programme.usesYearWeighting()` is true | Programme, ModuleResult, GradeDefinition, ProgrammeModule, ProgrammeYearWeight, QcaResult |

### TranscriptService
**Superclass / interfaces:** none

| Responsibilities | Collaborators |
|---|---|
| Build a transcript from approved records and QCA results; avoid duplicating source-of-truth data | StudentRepository, RegistrationRepository, ResultRepository, QcaService, Transcript |

### ProgressionService
**Superclass / interfaces:** none

| Responsibilities | Collaborators |
|---|---|
| Check whether a student meets the minimum performance standard; list all students below it with the reason; does not recommend or decide an outcome | QcaService, ModuleResult, ProgrammeModule, RegistrationRepository, StandardCheck |

### AccessPolicy
**Superclass / interfaces:** none

| Responsibilities | Collaborators |
|---|---|
| Decide whether a role may view a transcript, enter results or manage academic reference data; enforce own-record restriction for students | UserContext, UserRole, Student, ModuleResult |

## Storage and user interface

### CsvReader / CsvWriter
**Superclass / interfaces:** none

| Responsibilities | Collaborators |
|---|---|
| Read/write CSV according to quoted-field rules; handle commas, escaped quotes, empty fields and line breaks; report malformed rows clearly | All repositories |

### Repositories
**Superclass / interfaces:** repository classes may implement small repository interfaces if useful

| Responsibilities | Collaborators |
|---|---|
| Load and save one record type; map CSV rows to domain objects; enforce file-level uniqueness constraints; `ProgrammeRepository` creates the correct `Programme` subclass from `level` | CsvReader, CsvWriter, domain model |

### CommandLineInterface
**Superclass / interfaces:** none

| Responsibilities | Collaborators |
|---|---|
| Collect input, display menus and format output; create a UserContext for the demonstration; delegate all rules and persistence to services | Main, services, AccessPolicy |

### Main
**Superclass / interfaces:** none

| Responsibilities | Collaborators |
|---|---|
| Start the command-line application and hand control to the CLI | CommandLineInterface |

## Out of scope for this release

Award eligibility and classification, progression recommendations, examination-board decisions and research-programme progression are not modelled. See `DESIGN.md` section 2.2.
# Class Responsibility Collaboration (CRC) cards

These cards describe the implemented design for this release: undergraduate taught and taught postgraduate programmes, without award classification or progression recommendations. Every card corresponds to a class in `src/main/java/ie/ul/records/`, and the collaborators listed are the classes it actually uses (fields, constructor parameters or return types).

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
| Hold programme code, title, duration and department; declare abstract `usesYearWeighting()` and `getLevelName()` so QCA and transcripts treat the two programme types polymorphically. Curriculum and year weights are read separately by `ProgrammeRepository` | Department, ProgrammeRepository, QcaService, TranscriptService |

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
| Represent the active operator role and identifier; distinguish STUDENT, FACULTY, DEPARTMENT and ADMIN | AccessPolicy, CommandLineInterface |

### QcaResult
**Superclass / interfaces:** none

| Responsibilities | Collaborators |
|---|---|
| Carry the calculated QCA, quality credit score, attempted hours, non-quality hours, quality hours (attempted minus non-quality), whether the QCA is calculable and a note explaining why not; represent no-data safely | QcaService, TranscriptService, ProgressionService |

### StandardCheck
**Superclass / interfaces:** none

| Responsibilities | Collaborators |
|---|---|
| Hold the result of the minimum-standard check for one student: the student ID, whether QCA is at least 2.00, whether all prescribed credits are achieved, the QCA used and the deficient modules | ProgressionService, QcaResult, ModuleResult |

### Transcript
**Superclass / interfaces:** none

| Responsibilities | Collaborators |
|---|---|
| Hold a student's programme (and its level), approved result history in date order, a QCA for each semester and the cumulative QCA | TranscriptService, Student, Programme, ModuleResult, QcaResult |

## Service layer

### StudentService
**Superclass / interfaces:** none

| Responsibilities | Collaborators |
|---|---|
| Create students (rejecting a duplicate student ID) and find them by ID; field validation is done by the `Student` constructor | Student, StudentRepository |

### ProgrammeService
**Superclass / interfaces:** none

| Responsibilities | Collaborators |
|---|---|
| Create programmes (rejecting a duplicate programme code) and find them by code. Curriculum mappings and year weights are configured in the CSV files, not through this service | Programme, ProgrammeRepository |

### ModuleService
**Superclass / interfaces:** none

| Responsibilities | Collaborators |
|---|---|
| Create modules (rejecting a duplicate module code) and find them by code; positive credits are enforced by the `Module` constructor | Module, ModuleRepository |

### RegistrationService
**Superclass / interfaces:** none

| Responsibilities | Collaborators |
|---|---|
| Register students; validate student/programme references and programme year | Registration, StudentRepository, ProgrammeRepository, RegistrationRepository |

### ResultService
**Superclass / interfaces:** none

| Responsibilities | Collaborators |
|---|---|
| Validate and record results; retain every attempt; check that the student, programme and module exist, the student is registered for that programme year, the attempt number is new, the module is in that year's curriculum and the grade suits the participation type | ModuleResult, GradeService, StudentRepository, ProgrammeRepository, ModuleRepository, RegistrationRepository, ResultRepository |

### GradeService
**Superclass / interfaces:** none

| Responsibilities | Collaborators |
|---|---|
| Resolve grade codes; distinguish academic grades from administrative statuses; validate grade and participation compatibility. The C3 cap on capped repeats is not checked in this release (ASSUMPTIONS A-17) | GradeDefinition, GradeDefinitionRepository, ResultService |

### QcaService
**Superclass / interfaces:** none

| Responsibilities | Collaborators |
|---|---|
| Calculate semester and cumulative QCA using BigDecimal; count only approved latest attempts; round final QCA once to scale 2 with HALF_UP; apply non-quality treatment and undergraduate year weights; expose static calculate and latestAttempts so tests and ProgressionService share the same rules | Programme, ModuleResult, GradeDefinition, ProgrammeModule, ProgrammeYearWeight, QcaResult, ResultRepository, ProgrammeRepository, ModuleRepository, GradeDefinitionRepository, RegistrationRepository |

### TranscriptService
**Superclass / interfaces:** none

| Responsibilities | Collaborators |
|---|---|
| Build a transcript from approved results and QCA results (the programme comes from `QcaService.programmeOf`); avoid duplicating source-of-truth data | StudentRepository, ResultRepository, QcaService, Transcript |

### ProgressionService
**Superclass / interfaces:** none

| Responsibilities | Collaborators |
|---|---|
| Check rounded cumulative QCA and prescribed credits through the latest semester with an approved result; list students below standard; does not recommend or decide an outcome | QcaService, ModuleResult, ProgrammeModule, StandardCheck, ResultRepository, ProgrammeRepository, GradeDefinitionRepository, RegistrationRepository |

### AccessPolicy
**Superclass / interfaces:** none

| Responsibilities | Collaborators |
|---|---|
| Hold every role check, so the CLI never decides permissions: adding records (ADMIN), registering students (DEPARTMENT, ADMIN), entering results (FACULTY, ADMIN), viewing a student's records (students only their own) and listing students below standard (DEPARTMENT, ADMIN) | UserContext, UserRole, CommandLineInterface |

## Storage and user interface

### CsvReader / CsvWriter
**Superclass / interfaces:** none

| Responsibilities | Collaborators |
|---|---|
| Parse one physical CSV line at a time; support quoted commas, escaped quotes, empty fields and CRLF; report malformed rows with file and line number. Embedded line breaks inside quoted fields are unsupported | All repositories |

### Repository / AbstractCsvRepository
**Superclass / interfaces:** `Repository<T>` is an interface; `AbstractCsvRepository<T>` is an abstract class that implements it

| Responsibilities | Collaborators |
|---|---|
| `Repository<T>` declares `findAll()`, `findById(String)` and `save(T)`. `AbstractCsvRepository<T>` implements them once (template method) and leaves four hooks to subclasses: `fromRow`, `toRow`, `getId` and `header`. An invalid row is reported with the file name | CsvReader, CsvWriter |

### Repositories
**Superclass / interfaces:** `StudentRepository`, `DepartmentRepository` and `ModuleRepository` extend `AbstractCsvRepository<T>`; `ProgrammeRepository`, `RegistrationRepository`, `ResultRepository` and `GradeDefinitionRepository` implement `Repository<T>` directly because each has extra logic

| Responsibilities | Collaborators |
|---|---|
| Load and save one record type; map header-keyed CSV rows to domain objects. `ProgrammeRepository` creates the correct `Programme` subclass and also reads `programme_modules.csv` and `programme_year_weights.csv`; `RegistrationRepository` finds registrations by student; `ResultRepository` finds a student's approved results | CsvReader, CsvWriter, domain model |

### DepartmentRepository
**Superclass / interfaces:** `AbstractCsvRepository<Department>`

| Responsibilities | Collaborators |
|---|---|
| Load and save department reference records from `departments.csv` using `departmentCode` as the identifier | CsvReader, CsvWriter, Department |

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

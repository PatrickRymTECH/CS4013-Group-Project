# System design — UL Student Records System

**Status:** agreed baseline for the CS4013 group project  
**Regulatory reference:** University of Limerick, *Handbook of Academic Regulations and Procedures 2026/27*  
**Scope decision:** undergraduate taught programmes and taught postgraduate programmes. Award classification, progression recommendations, examination-board decisions and research programmes are out of scope for this release.

This is a design baseline, not a claim that the application already implements these features. Update this document when the implementation or a documented assumption changes.

## 1. Purpose and requirements

The application is a Java command-line student records system using CSV files for persistent data. It stores students, programmes, modules, registrations and results, calculates QCA, produces transcripts and identifies students who do not meet the minimum performance standard. It is an implementation of selected UL rules, not an official University system and not a complete implementation of every regulation.

### 1.1 Functional requirements

| ID | Requirement | This release |
|---|---|---|
| FR-01 | Add and find students | Required |
| FR-02 | Add and find taught programmes (undergraduate and postgraduate) | Required |
| FR-03 | Add and find modules | Required |
| FR-04 | Define which modules belong to each programme, part, year and semester | Required |
| FR-05 | Register a student on a programme | Required |
| FR-06 | Record module results and repeat attempts | Required, with attempt history retained |
| FR-07 | Calculate semester QCA | Required |
| FR-08 | Calculate cumulative/programme QCA | Required, with configurable year weighting for undergraduate programmes |
| FR-09 | Generate a transcript | Required |
| FR-10 | Identify students who do not meet the minimum performance standard | Required |
| FR-11 | Produce progression recommendations for examination-board review | Out of scope |
| FR-12 | Record examination-board decisions | Out of scope |
| FR-13 | Check award eligibility and classification | Out of scope |
| FR-14 | Apply every programme-specific exception in the UL handbook | Out of scope; document unsupported cases |

### 1.2 Actors and access boundaries

The project brief identifies three user groups: **Students**, **Faculty**, and **Departments**.

| Role | Permitted operations in the intended system |
|---|---|
| STUDENT | View their own transcript and calculated academic summary only |
| FACULTY | Look up student transcripts and enter results for modules they are authorised to teach |
| DEPARTMENT | View the list of students below the minimum standard and manage programme/module data |
| ADMIN | Optional local setup role for creating student, programme and module records; this is a project convenience, not a role specified in the brief |

Implement permissions in an `AccessPolicy` service rather than scattering role checks through the CLI. The CLI may ask the operator to select a role for demonstration. That is **not authentication** and must not be described as secure identity verification.

The application must not allow a student role to request another student's transcript.

## 2. Scope and programme model

### 2.1 Included programme types

- Undergraduate taught programmes.
- Taught postgraduate programmes.

The system must not assume every undergraduate programme has the same duration, structure or year weighting. Programme structure is data, not a hard-coded `if (year == 3)` rule.

### 2.2 Deliberately excluded from this release

- Award eligibility and degree classification (First, 2.1, 2.2, Third).
- Progression recommendations (annual repeats, link-in repeats, repeat semester/year) and examination-board decisions.
- Research master's, PhD, Structured PhD and professional doctorate progression.
- Every programme-specific regulation, placement exception, non-repeatable-module rule and exceptional-case decision.
- Full UL identity management, SIS integration, online grade approval and secure multi-user deployment.

The system reports **whether** a student meets the minimum standard. Deciding **what happens next** is left to the examination board and is not modelled.

### 2.3 Programme hierarchy

`Programme` is an abstract class with two concrete subclasses:

```text
Programme (abstract)
  ├── UndergraduateProgramme
  └── PostgraduateProgramme
```

| Behaviour | `UndergraduateProgramme` | `PostgraduateProgramme` |
|---|---|---|
| `usesYearWeighting()` | `true`: cumulative QCA applies the weights in `programme_year_weights.csv` | `false`: cumulative QCA is unweighted |
| `getLevelName()` | `"Undergraduate"` | `"Postgraduate"` |

The repository creates the correct subclass from the `level` column (`UNDERGRADUATE` or `POSTGRADUATE`). Services call these methods polymorphically and never check the level with `instanceof` or `if`.

Programme structure is represented by `ProgrammeModule` and `ProgrammeYearWeight` entries:

- `part`: programme part (for example, Part 1 / Part 2); use 0 when a programme has no parts.
- `yearOfStudy`: year within the programme/part.
- `semester`: AUTUMN or SPRING.
- `qcaWeight`: positive decimal weight used for undergraduate cumulative QCA.
- `qcaTreatment`: whether a module contributes quality hours or is treated as non-quality hours. This must be explicit; do not infer it from the module title.
- `componentType`: NORMAL, DISSERTATION or PROJECT (descriptive only in this release).

## 3. Domain model and package responsibilities

Use one public Java class or enum per file. Keep domain objects focused on state and invariants; place calculations and workflows in services.

### 3.1 `model` package

| Type | Main fields / responsibility |
|---|---|
| `Student` | `studentId`, `firstName`, `lastName`; validates identity fields |
| `Department` | `departmentCode`, `name` |
| `Programme` (abstract) | `programmeCode`, `title`, `durationYears`, `departmentCode`; abstract `usesYearWeighting()` and `getLevelName()` |
| `UndergraduateProgramme` | Extends `Programme`; uses year weighting |
| `PostgraduateProgramme` | Extends `Programme`; unweighted cumulative QCA |
| `ProgrammeModule` | `programmeCode`, `part`, `yearOfStudy`, `semester`, `moduleCode`, `required`, `componentType`, `qcaTreatment` |
| `ProgrammeYearWeight` | `programmeCode`, `part`, `yearOfStudy`, `qcaWeight` |
| `Module` | `moduleCode`, `title`, `credits`, `departmentCode`, `assessmentType` |
| `Registration` | `studentId`, `programmeCode`, `academicYear`, `part`, `yearOfStudy`, `registrationStatus` |
| `ModuleResult` | `resultId`, `studentId`, `programmeCode`, `moduleCode`, `academicYear`, `semester`, `part`, `yearOfStudy`, `attemptNumber`, `participationType`, `gradeCode`, optional `uncappedGradeCode`, `approved`, `recordedBy`, `recordedAt` |
| `GradeDefinition` | `gradeCode`, `gradeType`, optional `qpv`, `creditsAwarded`, `compensationAllowed`, `deficient`, `qcaTreatment` |
| `UserRole` | STUDENT, FACULTY, DEPARTMENT, ADMIN |
| Other enums | `Semester` (AUTUMN, SPRING), `GradeType`, `QcaTreatment` (QUALITY, NON_QUALITY, REVIEW_REQUIRED), `ParticipationType` (six types, 4.2), `RegistrationStatus` |
| `UserContext` | Current operator `role` and `userId` (a student's ID when the role is STUDENT) |
| `QcaResult` | Numeric QCA plus quality hours, non-quality hours, quality credit score and completeness metadata |
| `StandardCheck` | Result of the minimum-standard check for one student: `studentId`, `qcaAtLeastMinimum`, `allPrescribedCreditsAchieved`, the QCA used and the deficient modules |
| `Transcript` | Student, programme (with its level), approved results in date order, a QCA per semester and the cumulative QCA; generated from stored records, not a separate source of truth |

`GradeDefinition` is data-driven rather than a single enum containing every academic and administrative status. `ModuleResult` refers to a grade code and the grade definition supplies its meaning.

### 3.2 `service` package

| Type | Responsibility |
|---|---|
| `StudentService` | Create, validate and retrieve students |
| `ProgrammeService` | Create programmes (rejecting duplicate codes) and find them by code |
| `ModuleService` | Create and retrieve modules |
| `RegistrationService` | Register students and check programme membership |
| `ResultService` | Validate and record module results while preserving attempt history |
| `GradeService` | Resolve grade codes and enforce grade/participation compatibility |
| `QcaService` | Calculate semester and cumulative QCA, asking the `Programme` whether to apply year weights |
| `TranscriptService` | Build a transcript from approved results and QCA calculations |
| `ProgressionService` | Check the minimum performance standard for one student and list all students below it |
| `AccessPolicy` | Every role check: adding records (ADMIN), registering students (DEPARTMENT, ADMIN), entering results (FACULTY, ADMIN), viewing a student's records (students see only their own) and listing students below standard (DEPARTMENT, ADMIN) |

### 3.3 `storage` package

| Type | Responsibility |
|---|---|
| `CsvReader` / `CsvWriter` | Correctly parse and write quoted CSV fields, including commas and quotes |
| `Repository<T>` | Interface: `findAll()`, `findById(String)`, `save(T)` |
| `AbstractCsvRepository<T>` | Abstract base class implementing `Repository<T>` once; subclasses supply `fromRow`, `toRow`, `getId` and `header` (template method). Extended by the student, department and module repositories |
| `StudentRepository` | Student CSV persistence |
| `ProgrammeRepository` | Programme and programme-structure persistence; creates the correct `Programme` subclass from `level` |
| `DepartmentRepository` | Department reference-data persistence |
| `ModuleRepository` | Module persistence |
| `RegistrationRepository` | Registration persistence |
| `ResultRepository` | Result and attempt-history persistence |
| `GradeDefinitionRepository` | Grade definition lookup |

Repositories translate between CSV rows and domain objects. Business rules do not belong in CSV parsing classes. Do not use `String.split(",")` as a CSV parser because quoted fields may contain commas and escaped quotes. `CsvReader` reads the header first and returns each data row as a map keyed by column name. It supports empty fields, escaped double quotes and Windows line endings. It processes one physical line at a time, so embedded line breaks inside quoted values are unsupported. `CsvWriter` rejects embedded line breaks and writes through a temporary file before replacing the target. Repositories expose `findAll()`, `findById(String)` and `save(T)`; the parser itself only returns strings.

### 3.4 `ui` package

`Main` is the entry point and starts `CommandLineInterface`, which collects input and displays output. The CLI calls services; it does not calculate QCA or check the minimum standard itself. Prompts, formatting and input parsing are kept out of model classes.

## 4. Academic rules represented in this release

### 4.1 Academic grades and QPV

The 2026/27 handbook lists these academic grades:

| Grade | QPV | Credits awarded | Treatment |
|---|---:|---:|---|
| A1 | 4.00 | Yes | Quality grade |
| A2 | 3.60 | Yes | Quality grade |
| B1 | 3.20 | Yes | Quality grade |
| B2 | 3.00 | Yes | Quality grade |
| B3 | 2.80 | Yes | Quality grade |
| C1 | 2.60 | Yes | Quality grade |
| C2 | 2.40 | Yes | Quality grade |
| C3 | 2.00 | Yes | Quality grade |
| D1 | 1.60 | Yes | Quality grade; compensating fail |
| F | 0.00 | No | Quality grade; no compensation |
| NG | 0.00 | No | Quality grade; no compensation |
| P | — | Yes | Pass/fail grade; no QPV |
| N | — | No | Pass/fail grade; no QPV |

Do not include D2: it is not listed in the handbook's 2026/27 academic grade table. Do not assign numeric QPV to P or N. In the implementation fixtures, P and N are configured as `NON_QUALITY`; this is an explicit project interpretation of the non-quality-hours formula and should be checked against the detailed Student Handbook QCA guidance.

Administrative grades are separate in meaning from academic grades. The handbook lists EX, R, G, I, I2, M, RE, X, Y and W. Store their transcript code and meaning, but do not invent QPV values for them.

The handbook identifies F, NG, I, I2, M and N as deficient grades because credits have not been awarded. D1 is a compensating fail and is listed as credit-bearing. The application must distinguish `creditsAwarded`, `deficient` and `compensationAllowed`; these are not interchangeable flags.

### 4.2 Participation type and grade validation

The grade service validates the grade against the student's participation type before saving a result:

| Participation type | Permitted grade behaviour |
|---|---|
| NORMAL | Any grade except G, EX, R, RE, W, X, S or Y |
| PASS_FAIL | P or N only |
| AUDIT | G or NG only |
| REPEAT_UNCAPPED | Appropriate academic grade |
| REPEAT_CAPPED | Appropriate academic grade, capped to a maximum of C3 while retaining the actual grade for audit |
| CLEAR_INCOMPLETE | Appropriate academic grade |

This release stores the uncapped grade for a capped repeat but does not enforce the C3 cap (ASSUMPTIONS A-17).

Do not confuse the participation type `PASS_FAIL` with the academic grade `P`.

### 4.3 QCA calculation

The handbook defines semester QCA as:

`QCA = sum(QCS) / (sum(attempted hours) - sum(non-Q hours))`

where a module's `QCS = QPV × module credit value`.

Implementation requirements:

1. Use `BigDecimal` for QPV, QCS, weighted totals and QCA calculations. Do not use `double` or construct decimals from floating-point values.
2. Keep intermediate arithmetic exact. Round only the final QCA to 2 decimal places using `RoundingMode.HALF_UP`. Compare that rounded result with `2.00` using `compareTo`, so a displayed 2.00 cannot be reported below the minimum.
3. Check the denominator before division. A zero denominator returns a not-calculable result, not 0.00.
4. Include quality grades A1 through NG in the quality-credit calculation, including F/NG at QPV 0.00 and D1 at QPV 1.60.
5. P and N are `NON_QUALITY`: their credits are excluded from the denominator. Administrative grades follow their explicit `qcaTreatment`; `REVIEW_REQUIRED` stops the calculation rather than being converted to QPV 0.00.
6. Calculate semester QCA from approved results in the requested academic year and semester.
7. Calculate cumulative QCA across approved programme results, selecting the latest approved attempt for each student/programme/module (highest attempt number, then latest recorded timestamp). The full approved attempt history remains available to the transcript.
8. If `programme.usesYearWeighting()` is true, apply the configured year weight to both QCS and attempted credits; otherwise cumulative QCA is unweighted.

**Limitation:** the handbook refers readers to the Student Handbook's detailed "Calculating QCA" section, which was not part of the supplied sources. This release documents and tests its own interpretation of non-quality hours and weighted cumulative calculations.

### 4.4 Minimum performance standard

The general minimum academic performance standard is a cumulative QCA of at least 2.00 **and** full credits in all prescribed modules to date. `ProgressionService` reports both conditions separately in a `StandardCheck`:

- `qcaAtLeastMinimum`
- `allPrescribedCreditsAchieved`

Only when both are true does the student meet the minimum standard. For this release, required modules in a programme part/year are treated as due through the latest semester with an approved result in that academic year; a required module in that period with no approved credit-bearing result is deficient. This is a documented implementation assumption, not a complete interpretation of every programme calendar. Students who do not meet the standard are listed with the reason (low QCA, deficient modules, or both). The system does not recommend or decide an outcome.

### 4.5 Rules intentionally not automated

- Award eligibility and classification.
- Progression options (annual repeats, link-in repeats, repeat semester/year, termination) and board decisions.
- Programme-specific regulations (for example, placement, non-repeatable modules and special minimum grades).
- Exceptional circumstances, appeals and incomplete-grade committee decisions.
- Detailed QCA edge cases not explained in the supplied handbook.

## 5. CSV data contracts

All CSV files live in `data/`. The header row is mandatory and must match the tests exactly. IDs are strings (do not parse student IDs as numbers). Dates use ISO-8601. Boolean values are `true`/`false`. Decimal values use a dot.

| File | Header | Purpose |
|---|---|---|
| `students.csv` | `studentId,firstName,lastName` | Student identity |
| `departments.csv` | `departmentCode,name` | Department reference data |
| `programmes.csv` | `programmeCode,title,level,durationYears,departmentCode` | Programme metadata; `level` selects the subclass |
| `modules.csv` | `moduleCode,title,credits,departmentCode,assessmentType` | Module catalogue |
| `programme_modules.csv` | `programmeCode,part,yearOfStudy,semester,moduleCode,required,componentType,qcaTreatment` | Programme curriculum map |
| `programme_year_weights.csv` | `programmeCode,part,yearOfStudy,qcaWeight` | Cumulative QCA weighting by programme year |
| `registrations.csv` | `studentId,programmeCode,academicYear,part,yearOfStudy,registrationStatus` | Student's programme registration |
| `grade_scale.csv` | `gradeCode,gradeType,qpv,creditsAwarded,compensationAllowed,deficient,qcaTreatment,description` | Academic and administrative grade definitions; blank QPV means no QPV |
| `results.csv` | `resultId,studentId,programmeCode,moduleCode,academicYear,semester,part,yearOfStudy,attemptNumber,participationType,gradeCode,uncappedGradeCode,approved,recordedBy,recordedAt` | Result and repeat-attempt history |

A `results.csv` row represents one attempt. Do not overwrite an earlier attempt when a repeat is recorded. For capped repeats, retain the uncapped grade in `uncappedGradeCode` for audit while `gradeCode` stores the capped grade. QCA selects only the latest approved attempt per module; transcripts retain the approved attempt history.

`grade_scale.csv` is reference data. The CSV parser must accept an empty `qpv` field as null. A grade's `qcaTreatment` is `QUALITY`, `NON_QUALITY` or `REVIEW_REQUIRED`; `REVIEW_REQUIRED` stops the calculation rather than guessing. P and N are configured as `NON_QUALITY` in the supplied fixtures.

## 6. Validation and integrity rules

- Student, programme, module and result identifiers must be non-empty and unique where appropriate.
- A registration must reference an existing student and programme.
- A programme-module mapping must reference an existing programme and module.
- A result must reference an existing student, programme, module and grade code, and the student must be registered on that programme for the relevant academic year.
- Boolean CSV values must be exactly `true` or `false`; malformed values are errors, not silently interpreted as false.
- Credits must be positive; QCA weights must be positive; attempt numbers must be positive integers.
- Grade codes must exist in `grade_scale.csv`; do not accept unknown values or silently map them to F.
- Results are not considered official until `approved=true`. Transcripts make provisional status clear or exclude those results.

## 7. Testing strategy

Test domain validation, CSV parsing and service behaviour. The highest-risk tests are:

1. Every academic grade's QPV and credit-award behaviour, especially D1 vs F/NG and P/N with no QPV.
2. Administrative grades are not accidentally treated as QPV 0.00.
3. Semester QCA with mixed credit values and a zero-QPV F/NG result.
4. Non-quality hours excluded from the denominator and a zero denominator handled safely.
5. Cumulative QCA with year weights for an undergraduate programme and without weights for a postgraduate programme.
6. Minimum standard requires both cumulative QCA ≥ 2.00 and full prescribed credits.
7. Participation-type validation, including capped-repeat retention of the uncapped grade.
8. Quoted CSV values containing commas, double quotes and empty values; malformed quotes and unsupported embedded line breaks.
9. Role policy prevents students from viewing another student's transcript.
10. The repository creates `UndergraduateProgramme` and `PostgraduateProgramme` from the `level` column.

Use small fixtures with expected calculations written down. Avoid tests that merely repeat the implementation's formula without independently checking the expected result.

## 8. Design decisions

| Decision | Choice | Reason |
|---|---|---|
| Programme scope | Undergraduate taught + taught postgraduate | Covers the brief's programme types while keeping the release achievable |
| Programme variation | Abstract `Programme` with two subclasses | Real behavioural difference (year weighting) handled by polymorphism instead of `if` checks |
| Grade representation | Data-driven `GradeDefinition` | Academic grades and administrative statuses have different QPV/credit semantics |
| QCA numeric type | `BigDecimal` | Avoid binary floating-point rounding surprises |
| Persistence | CSV repositories | Required by the project brief and easy to inspect |
| CSV parsing | Own `CsvReader`/`CsvWriter`; quoted fields and atomic writes, no embedded line breaks | Keeps the build dependency-free and avoids `split(",")` parsing errors |
| QCA rounding | `BigDecimal`; final QCA rounded to scale 2 with `HALF_UP`; compare rounded value to 2.00 | Avoids binary floating-point errors and keeps displayed QCA consistent with standard check |
| Repeat attempts | Latest approved attempt per module counts for QCA; approved history remains on transcript | Avoids counting multiple attempts for one module in cumulative QCA |
| Progression | Minimum-standard check only | The brief asks to identify students below standard; board outcomes are discretionary |
| Awards | Not implemented | Not required by the brief; reduces scope |
| Authentication | Not in this release | The project brief identifies roles but does not specify a login protocol |

## 9. Source references

- Project brief: *CS4013 Software Development Project AY26/27*, "UL Student Records Systems", system requirements and core features (pp. 1–2).
- UL *Handbook of Academic Regulations and Procedures 2026/27*: MS 2.5.2–2.5.5 (academic and administrative grades); AR 1.5.3 (minimum performance standard); SP 3.3.1 (QCA).
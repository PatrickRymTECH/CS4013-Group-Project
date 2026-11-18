# System design — UL Student Records System

**Status:** agreed baseline for the CS4013 group project  
**Regulatory reference:** University of Limerick, *Handbook of Academic Regulations and Procedures 2026/27*  
**Scope decision:** undergraduate taught programmes and taught postgraduate programmes. Research programmes are explicitly out of scope for the first implementation, but the design leaves room for a separate research-progression strategy.

This is a design baseline, not a claim that the application already implements these features. Update this document when the implementation or a documented assumption changes.

## 1. Purpose and requirements

The application is a Java command-line student records system using CSV files for persistent data. It should support the representative taught-programme requirements below. It is an implementation of selected UL rules, not an official University system and not a complete implementation of every regulation.

### 1.1 Functional requirements

| ID | Requirement | First implementation |
|---|---|---|
| FR-01 | Add and find students | Required |
| FR-02 | Add and find taught programmes | Required |
| FR-03 | Add and find modules | Required |
| FR-04 | Define which modules belong to each programme, part, year and semester | Required |
| FR-05 | Register a student on a programme | Required |
| FR-06 | Record module results and repeat attempts | Required, with attempt history retained |
| FR-07 | Calculate semester QCA | Required |
| FR-08 | Calculate cumulative/programme QCA | Required, with configurable year weighting |
| FR-09 | Generate a transcript | Required |
| FR-10 | Identify whether the published minimum performance standard is met | Required |
| FR-11 | Produce a progression recommendation for an examination-board review | Required, representative rules only |
| FR-12 | Record the board's final decision separately from the calculated recommendation | Required |
| FR-13 | Check taught-programme award eligibility and classification | Planned extension after core QCA/progression |
| FR-14 | Apply every programme-specific exception in the UL handbook | Out of scope; document unsupported cases |

### 1.2 Actors and access boundaries

The project brief identifies three user groups: **Students**, **Faculty**, and **Departments**.

| Role | Permitted operations in the intended system |
|---|---|
| STUDENT | View their own transcript and calculated academic summary only |
| FACULTY | Look up student transcripts and enter results for modules they are authorised to teach |
| DEPARTMENT | Review progression reports, record examination-board recommendations and decisions, and manage programme/module data |
| ADMIN | Optional local setup role for creating student, programme and module records; this is a project convenience, not a role specified in the brief |

Implement permissions in an `AccessPolicy` service rather than scattering role checks through the CLI. The first CLI may ask the operator to select a role for demonstration. That is **not authentication** and must not be described as secure identity verification. A real login system and staff-to-module authorisation data are future extensions.

The application must not allow a student role to request another student's transcript. Faculty access to results entry should be checked against an explicit module assignment if that feature is enabled.

## 2. Scope and programme model

### 2.1 Included programme types

The initial scope includes:

- Undergraduate taught programmes (including bachelor-level awards and, where configured, taught diplomas/certificates).
- Taught postgraduate programmes, including taught master's programmes.

The system must not assume every undergraduate programme has the same duration, structure or year weighting. Programme structure is data, not a hard-coded `if (year == 3)` rule.

### 2.2 Deliberately excluded from the first release

- Research master's, traditional PhD, Structured PhD and professional doctorate progression.
- Research Review Panels, Research Confirmation Panels and research progression appeal outcomes.
- Every programme-specific regulation, placement exception, non-repeatable-module rule and exceptional-case decision.
- Full UL identity management, SIS integration, online grade approval and secure multi-user deployment.

Research progression is materially different from taught progression. The handbook describes annual Research Review Panels and status outcomes such as G/NG, followed where necessary by a Research Confirmation Process with outcomes including G/T/W. Do not model this as the taught QCA algorithm. A future `ResearchProgressionRule` should be separate from `TaughtProgressionRule`.

### 2.3 Programme configuration

A `Programme` contains its identity and award metadata. Its structure is represented by `ProgrammeModule` entries and `ProgrammeYearWeight` entries:

- `level`: UNDERGRADUATE or POSTGRADUATE.
- `programmeType`: TAUGHT in the current release.
- `awardType`: BACHELOR, TAUGHT_MASTERS, DIPLOMA, CERTIFICATE, or another explicitly configured taught award type.
- `part`: programme part (for example, Part 1 / Part 2); use 0 or an agreed sentinel when a programme has no parts.
- `yearOfStudy`: year within the programme/part.
- `semester`: AUTUMN, SPRING, or another explicitly configured period where needed.
- `yearWeight`: positive decimal weight used for cumulative QCA where the programme rules require weighting.
- `moduleCredits`: the module's credit value.
- `qcaTreatment`: whether a module/result contributes quality hours or is treated as non-quality hours. This must be explicit; do not infer it from the module title.
- `componentType`: NORMAL, DISSERTATION, PROJECT, or another configured component.

For programmes with a three-year Part 2, the handbook gives a relative weighting example in which Part 2 Year 1 has factor 1 and the next two years have factor 2 each (overall 1:2:2). Store the applicable weight against each programme year. Do not apply this example to every programme automatically.

## 3. Domain model and package responsibilities

Use one public Java class or enum per file. Keep domain objects focused on state and invariants; place calculations and workflows in services.

### 3.1 `model` package

| Type | Main fields / responsibility |
|---|---|
| `Student` | `studentId`, `firstName`, `lastName`; validates identity fields |
| `Department` | `departmentCode`, `name` |
| `Programme` | `programmeCode`, `title`, `level`, `programmeType`, `awardType`, `durationYears`, `departmentCode`, `progressionRuleSet`, `awardRuleSet` |
| `ProgrammeModule` | `programmeCode`, `part`, `yearOfStudy`, `semester`, `moduleCode`, `required`, `componentType`, `qcaTreatment` |
| `ProgrammeYearWeight` | `programmeCode`, `part`, `yearOfStudy`, `qcaWeight` |
| `Module` | `moduleCode`, `title`, `credits`, `departmentCode`, `assessmentType` |
| `Registration` | `studentId`, `programmeCode`, `academicYear`, `part`, `yearOfStudy`, `registrationStatus` |
| `ModuleResult` | `resultId`, `studentId`, `programmeCode`, `moduleCode`, `academicYear`, `semester`, `part`, `yearOfStudy`, `attemptNumber`, `participationType`, `gradeCode`, optional `uncappedGradeCode`, `approved`, `recordedBy`, `recordedAt` |
| `GradeDefinition` | `gradeCode`, `gradeType`, optional `qpv`, `creditsAwarded`, `compensationAllowed`, `deficient`, `qcaTreatment` |
| `UserRole` | STUDENT, FACULTY, DEPARTMENT, ADMIN |
| `UserContext` | Current operator role and, when available, their user/staff/student identifier |
| `ProgressionReview` | Review period, calculated evidence, recommendation, board decision, decision-maker and notes |
| `QcaResult` | Numeric QCA plus quality hours, non-quality hours, quality credit score and completeness metadata |
| `Transcript` | Ordered transcript entries and academic summary; generated from stored records, not a separate source of truth |
| `AwardEligibility` | Eligibility result, classification if applicable, unmet requirements and explanatory reasons |

`GradeDefinition` is data-driven rather than a single enum containing every academic and administrative status. `ModuleResult` refers to a grade code and the grade definition supplies its meaning.

### 3.2 `service` package

| Type | Responsibility |
|---|---|
| `StudentService` | Create, validate and retrieve students |
| `ProgrammeService` | Create programmes and validate their module/year structure |
| `ModuleService` | Create and retrieve modules |
| `RegistrationService` | Register students and check programme membership |
| `ResultService` | Validate and record module results while preserving attempt history |
| `GradeService` | Resolve grade codes and enforce grade/participation compatibility |
| `QcaService` | Calculate semester, year and cumulative QCA using the configured QCA treatment and year weights |
| `TranscriptService` | Build a transcript from registrations, results and QCA calculations |
| `ProgressionService` | Select a progression strategy and produce an evidence-based recommendation |
| `TaughtProgressionRule` | Evaluate the representative taught-programme minimum standard and review stage |
| `AwardService` | Evaluate configured taught award requirements and classification thresholds |
| `AccessPolicy` | Check whether the current role may perform an operation on a record |
| `ValidationService` | Shared validation helpers only where they do not belong naturally to a domain/service class |

Use interfaces for policy variation where it creates real flexibility:

```text
ProgressionRule
  └── TaughtProgressionRule

AwardRule
  ├── UndergraduateAwardRule
  └── TaughtMastersAwardRule
```

`Programme` refers to a rule-set key or injected strategy; it should not contain large blocks of regulation logic. Do not create subclasses solely to demonstrate inheritance when composition is clearer.

### 3.3 `storage` package

| Type | Responsibility |
|---|---|
| `CsvReader` / `CsvWriter` | Correctly parse and write quoted CSV fields, including commas, quotes and newlines |
| `StudentRepository` | Student CSV persistence |
| `ProgrammeRepository` | Programme and programme-structure persistence |
| `ModuleRepository` | Module persistence |
| `RegistrationRepository` | Registration persistence |
| `ResultRepository` | Result and attempt-history persistence |
| `GradeDefinitionRepository` | Grade definition lookup |
| `ProgressionReviewRepository` | Board review/decision persistence |

Repositories should translate between CSV rows and domain objects. Business rules do not belong in CSV parsing classes. Do not use `String.split(",")` as a CSV parser because quoted fields may contain commas and escaped quotes.

### 3.4 `ui` package

Keep `Main` as the entry point. Add a small `CommandLineInterface`/menu class to collect input and display output. The CLI should call services, not calculate QCA or decide progression itself. Keep prompts, formatting and input parsing out of model classes.

## 4. Academic rules represented in the first release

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

Do not include D2: it is not listed in the handbook's 2026/27 academic grade table. Do not assign numeric QPV to P or N.

Administrative grades are separate in meaning from academic grades. The handbook lists EX, R, G, I, I2, M, RE, X, Y and W. Store their transcript code and meaning, but do not invent QPV values for them. The implementation should use a grade-definition category (ACADEMIC or ADMINISTRATIVE) and nullable QPV/credit fields where appropriate.

The handbook identifies F, NG, I, I2, M and N as deficient grades because credits have not been awarded. D1 is a compensating fail and is listed as credit-bearing. The application must distinguish `creditsAwarded`, `deficient` and `compensationAllowed`; these are not interchangeable flags.

### 4.2 Participation type and grade validation

The handbook's grading procedure links the permitted grade to the student's participation type. The grade service must validate this before saving a result:

| Participation type | Permitted grade behaviour |
|---|---|
| NORMAL | Any grade except G, EX, R, RE, W, X, S or Y |
| PASS_FAIL | P or N only |
| AUDIT | G or NG only |
| REPEAT_UNCAPPED | Appropriate academic grade |
| REPEAT_CAPPED | Appropriate academic grade, capped to a maximum of C3 while retaining the actual grade for audit |
| CLEAR_INCOMPLETE | Appropriate academic grade |

The enum names above are application names for the participation categories in the handbook (N, P, G, No cap, Cap and I clear). Do not confuse the participation type `P` with the academic grade `P`.

### 4.2 QCA calculation

The handbook defines semester QCA as:

`QCA = sum(QCS) / (sum(attempted hours) - sum(non-Q hours))`

where a module's `QCS = QPV × module credit value`. The denominator is therefore not automatically the sum of every registered module's credits. Results without a QPV require explicit non-quality-hour treatment.

Implementation requirements:

1. Use `BigDecimal` for QPV, weighted totals and QCA calculations; define one rounding policy in `QcaService` and test it.
2. Include quality grades A1 through NG in the quality-credit calculation, including F/NG at QPV 0.00 and D1 at QPV 1.60.
3. Exclude configured non-quality hours from the QCA denominator. P/N and administrative statuses have no QPV; their exact treatment must be driven by `qcaTreatment`, not a null-to-zero conversion.
4. Calculate semester QCA from results in the requested semester.
5. Calculate cumulative QCA across the relevant programme history, applying the configured programme-year weighting to both quality credit score and quality hours where the programme's weighting rule requires it.
6. Return a clear `NO_QCA_DATA`/not-calculable result when the denominator is zero; never divide by zero or silently report 0.00.
7. Keep the calculation trace (included results, excluded non-quality hours, weights and denominator) available for tests and transcript explanation.

**Important limitation:** the handbook itself refers readers to the Student Handbook's detailed “Calculating QCA” section. That detailed companion explanation was not part of the supplied source set. The first release must therefore document and test its interpretation of non-quality hours and weighted cumulative calculations, and must not claim to reproduce every UL QCA edge case until checked against that detailed guidance.

### 4.3 Minimum performance standard

The general minimum academic performance standard is a cumulative QCA of at least 2.00 **and** full credits in all prescribed modules to date, unless the Academic Council has specified otherwise. The application should report both conditions separately:

- `qcaAtLeastMinimum`
- `allPrescribedCreditsAchieved`

Only when both are true should the basic minimum-standard check return `MEETS_MINIMUM_STANDARD`.

### 4.4 Taught progression reviews

Progression is not a simple automatic consequence of one QCA value. The handbook describes Faculty Examination Boards reviewing students and making decisions/recommendations, with the Academic Council Grading Committee confirming or amending progression decisions. Model the two layers separately:

1. `ProgressionService` calculates the student's status and a rule-based recommendation.
2. An authorised Department/Board user records the actual board decision and rationale.

The representative rules implemented initially are:

| Review stage | Scope / representative options |
|---|---|
| After Autumn | Critical review applies to students due to start Cooperative Education or another professional placement in Spring. For students below standard, the handbook lists annual repeats for up to two Autumn modules (excluding I grades), repeat a full semester, repeat the full year, or enrolment termination. Annual-repeat eligibility requires residual QCA ≥ 2.00. |
| After Spring | All students are subject to critical review. For students below standard, the handbook lists annual repeats for up to four modules in a two-semester academic year, repeat a full semester, repeat the full year, or enrolment termination. Annual-repeat eligibility requires residual QCA ≥ 2.00. |
| After annual repeats | Students who availed of annual repeats and remain below standard cannot proceed to the next year (subject to the handbook's stated exception). The handbook lists link-in repeats for up to two deficient or compensating-fail modules in one semester, repeat a full semester, repeat the full year, or enrolment termination. |

The application may flag eligibility and list permitted options, but must not automatically choose a discretionary board outcome. The first release should clearly label any unsupported placement/programme-specific exception as “manual board review required”.

### 4.5 Taught awards

For bachelor's degrees, diplomas and certificates, the handbook requires all programme requirements, a minimum final cumulative QCA of 2.00 and full credits in all prescribed modules, subject to programme-specific rules. The stated classification thresholds are:

| Classification | Minimum cumulative QCA |
|---|---:|
| First class honours | 3.30 |
| Second class honours grade 1 (2.1) | 2.90 |
| Second class honours grade 2 (2.2) | 2.50 |
| Third class honours | 2.00 |

For taught master's degrees, the handbook additionally requires at least C3 in the dissertation component, full credits and minimum final cumulative QCA 2.00. The same classification thresholds are stated for honours awards.

For a programme with Part 1 and Part 2, the bachelor's award/classification is based on Part 2 only. Where Part 2 has more than two years, the handbook specifies relative weighting 1:2:2 for Part 2 Years 1, 2 and 3 respectively. Store this as programme configuration and test it with a dedicated fixture. Do not apply it to taught master's programmes or all programmes by default.

### 4.6 Rules intentionally not automated

- Board discretion and decisions outside the marginal performance limits.
- Programme-specific regulations (for example, placement, non-repeatable modules and special minimum grades).
- Exceptional circumstances, appeals, incomplete-grade committee decisions and status-committee processes.
- Full repeat/capping/link-in policy beyond the representative progression options listed above.
- Detailed QCA edge cases not explained in the supplied handbook extract/companion Student Handbook.

## 5. CSV data contracts

All CSV files live in `data/`. The header row is mandatory and must match the tests exactly. IDs are strings (do not parse student IDs as numbers). Dates use ISO-8601 (`YYYY-MM-DD` or date-time). Boolean values are `true`/`false`. Decimal values use a dot.

| File | Header | Purpose |
|---|---|---|
| `students.csv` | `studentId,firstName,lastName` | Student identity |
| `departments.csv` | `departmentCode,name` | Department reference data |
| `programmes.csv` | `programmeCode,title,level,programmeType,awardType,durationYears,departmentCode,progressionRuleSet,awardRuleSet` | Programme metadata and selected policies |
| `modules.csv` | `moduleCode,title,credits,departmentCode,assessmentType` | Module catalogue |
| `programme_modules.csv` | `programmeCode,part,yearOfStudy,semester,moduleCode,required,componentType,qcaTreatment` | Programme curriculum map |
| `programme_year_weights.csv` | `programmeCode,part,yearOfStudy,qcaWeight` | Cumulative QCA / award weighting by programme year |
| `registrations.csv` | `studentId,programmeCode,academicYear,part,yearOfStudy,registrationStatus` | Student's programme registration |
| `grade_scale.csv` | `gradeCode,gradeType,qpv,creditsAwarded,compensationAllowed,deficient,qcaTreatment,description` | Academic and administrative grade definitions; blank QPV means no QPV |
| `results.csv` | `resultId,studentId,programmeCode,moduleCode,academicYear,semester,part,yearOfStudy,attemptNumber,participationType,gradeCode,uncappedGradeCode,approved,recordedBy,recordedAt` | Result and repeat-attempt history |
| `progression_reviews.csv` | `reviewId,studentId,programmeCode,academicYear,reviewStage,calculatedQca,meetsMinimumStandard,recommendation,boardDecision,boardName,decisionDate,notes` | Computed recommendation and separate board decision |

A `results.csv` row represents one attempt. Do not overwrite an earlier attempt when a repeat is recorded. `participationType` records the participation category used for grade validation (NORMAL, PASS_FAIL, AUDIT, REPEAT_UNCAPPED, REPEAT_CAPPED or CLEAR_INCOMPLETE). For capped repeats, retain the uncapped grade in `uncappedGradeCode` for audit while `gradeCode` stores the capped grade. The transcript service determines how attempts and administrative transcript codes are displayed according to the chosen, documented repeat implementation.

`grade_scale.csv` is reference data. The CSV parser must accept an empty `qpv` field as null. A grade's `qcaTreatment` should be `QUALITY`, `NON_QUALITY` or `REVIEW_REQUIRED`; `REVIEW_REQUIRED` prevents the calculation from silently guessing. If the grade definition says `REVIEW_REQUIRED`, a programme-module mapping may resolve it only when that mapping explicitly marks the module as `NON_QUALITY`; otherwise calculation must stop and request review. `participationType` must also be stored for each result because the handbook restricts which grades may be awarded for normal, pass/fail, audit, capped-repeat and other participation types.

## 6. Validation and integrity rules

- Student, programme, module and result identifiers must be non-empty and unique where appropriate.
- A registration must reference an existing student and programme.
- A programme-module mapping must reference an existing programme and module.
- A result must reference an existing student, programme, module and grade code, and the student must be registered on that programme for the relevant academic year.
- A result's module must be part of the programme curriculum unless an explicitly documented exception applies.
- Credits must be positive; QCA weights must be positive; attempt numbers must be positive integers.
- Grade codes must exist in `grade_scale.csv`; do not accept unknown values or silently map them to F.
- Results are not considered official/published until `approved=true`. Transcript views should make provisional/unapproved status clear or exclude those results according to the chosen workflow.
- A board decision must never overwrite the calculated recommendation; retain both fields and the decision rationale.
- CSV writes should be atomic where practical (write a temporary file, then replace the original) to reduce corruption risk.

## 7. Testing strategy

Test domain validation, CSV parsing, service behaviour and end-to-end CLI flows. The highest-risk tests are:

1. Every academic grade's QPV and credit-award behaviour, especially D1 vs F/NG and P/N with no QPV.
2. Administrative grades are not accidentally treated as QPV 0.00.
3. Semester QCA with mixed credit values and a zero-QPV F/NG result.
4. Non-quality hours excluded from the denominator and a zero denominator handled safely.
5. Cumulative QCA with different year weights and Part 2 award weighting.
6. Minimum standard requires both cumulative QCA ≥ 2.00 and full prescribed credits.
7. Autumn review eligibility and two-module repeat cap; Spring four-module cap; post-annual-repeat two-module link-in option.
8. Board decision remains distinct from recommendation.
9. Taught master's award requires dissertation grade C3 or better as well as credits and QCA.
10. Participation-type validation, including capped-repeat retention of the uncapped grade.
11. Quoted CSV values containing commas, double quotes, empty values and line breaks.
12. Role policy prevents students from viewing another student's transcript and restricts result entry appropriately.

Use small fixtures with expected calculations written down. Avoid tests that merely repeat the implementation's formula without independently checking the expected result.

## 8. Design decisions

| Decision | Choice | Reason |
|---|---|---|
| Programme scope | Undergraduate taught + taught postgraduate | Broad enough to model two taught award contexts while keeping research progression separate |
| Programme variation | Composition/strategy interfaces | Different programme rules without a brittle inheritance tree |
| Grade representation | Data-driven `GradeDefinition` | Academic grades and administrative statuses have different QPV/credit semantics |
| QCA numeric type | `BigDecimal` | Avoid binary floating-point rounding surprises |
| Persistence | CSV repositories | Required by the project brief and easy to inspect |
| CSV parsing | Proper quoted-field parser (or a small well-tested parser) | `split(",")` is not CSV-compliant |
| Progression | Recommendation then board decision | Preserves the handbook's examination-board discretion |
| Authentication | Not in first release | The project brief identifies roles/permissions but does not specify a secure login protocol |
| Research progression | Future strategy, not a taught-programme subclass | Research progression is annual-review/panel based, not taught QCA progression |

## 9. Source references

- Project brief: *CS4013 Software Development Project AY26/27*, “UL Student Records Systems”, system requirements and core features (pp. 1–2).
- UL *Handbook of Academic Regulations and Procedures 2026/27*: MS 2.5.2–2.5.5 (academic and administrative grades); MS 2.6 (bachelor's degrees, diplomas and certificates); MS 2.7 (taught master's); AR 1.5.3 (minimum performance standard); SP 3.3.1–3.3.7 (QCA and taught progression).
- Research progression (excluded from release 1): handbook SP 5.6.1–5.6.9.

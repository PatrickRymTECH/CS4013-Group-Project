# Assumptions and implementation boundaries

This file distinguishes rules stated in the supplied UL 2026/27 Handbook from choices made to keep this implementation manageable. A documented assumption is not an official UL rule.

## 1. Verified handbook values

| Item | Handbook position | Source |
|---|---|---|
| Minimum performance standard | Cumulative QCA ≥ 2.00 **and** full credits in all prescribed modules to date, unless otherwise specified | AR 1.5.3 |
| Academic grade QPVs | A1 4.00; A2 3.60; B1 3.20; B2 3.00; B3 2.80; C1 2.60; C2 2.40; C3 2.00; D1 1.60; F 0.00; NG 0.00; P/N have no QPV | MS 2.5.2 |
| Credits | A1–D1 award credits; F/NG/N do not; P awards credits | MS 2.5.2 |
| Deficient grades | F, NG, I, I2, M and N are deficient | MS 2.5.4 |
| D1 | Compensating fail; QPV 1.60; credits awarded | MS 2.5.2 |
| QCA formula | Sum QCS divided by sum attempted hours minus sum non-Q hours; QCS = QPV × module credit value | SP 3.3.1.2 |
| Programme year weighting | Programme years have weighting factors; handbook gives the three-year Part 2 example of 1, 2, 2 | SP 3.3.1.2 |

## 2. Administrative grades

The handbook lists EX, R, G, I, I2, M, RE, X, Y and W as administrative grades/statuses. They must not be represented as ordinary numeric academic grades. Their QPV is blank/not applicable. The `grade_scale.csv` file records their transcript meaning and explicit calculation treatment.

## 3. Project decisions (not claims about UL policy)

| # | Assumption / decision | Reason | Validation needed |
|---|---|---|---|
| A-01 | This release supports undergraduate taught and taught postgraduate programmes only, modelled as two subclasses of an abstract `Programme` | Covers the brief's programme types while keeping the release achievable | No |
| A-02 | Programme structure (curriculum and year weights) is configuration data, not hard-coded by degree name | Programmes differ in structure and exceptions | Validate each sample programme configuration |
| A-03 | Result attempts are append-only. Transcripts retain approved attempt history, while QCA uses the latest approved attempt for each student/programme/module combination (highest attempt number, then latest recorded timestamp) | Preserves audit history while preventing repeated attempts from being counted multiple times in QCA | Confirm against the detailed Student Handbook QCA guidance |
| A-04 | Only approved results appear as confirmed results on a transcript; provisional results are clearly labelled or withheld | Avoids presenting unapproved results as final | Confirm CLI workflow |
| A-05 | P and N are treated as `NON_QUALITY` and excluded from the QCA denominator; administrative grades follow their explicit `qcaTreatment` in `grade_scale.csv`. `REVIEW_REQUIRED` stops QCA calculation rather than being converted to zero | A missing QPV is not the same as a quality fail with QPV 0.00 | Check detailed Student Handbook QCA guidance |
| A-06 | QCA year weights are stored per programme, part and year and applied to undergraduate programmes only; postgraduate cumulative QCA is unweighted | Handbook says programme-year factors vary; taught postgraduate programmes are typically one year | Configure representative programme fixtures |
| A-07 | All QPV, QCS, weighted totals and QCA intermediates use `BigDecimal`. The final QCA is rounded once to 2 decimal places using `HALF_UP`; the 2.00 minimum is checked against that rounded value | Avoid binary floating-point errors and keep the displayed QCA consistent with the minimum-standard result | Implemented and covered by calculation tests |
| A-08 | ProgressionService only reports whether the minimum standard is met and why; it does not recommend or record a progression outcome | The brief asks to identify students below standard; board outcomes are discretionary | No |
| A-09 | Role selection in the local CLI is a demonstration only, not authentication | Login/security protocol is not specified in the project brief | Add authentication only if the project scope expands |
| A-10 | The project uses its own `CsvReader` and `CsvWriter`, with no external CSV dependency. Quoted commas, escaped double quotes and empty fields are supported; rows are returned as maps keyed by header. Embedded line breaks inside values are unsupported, and the writer rejects them | Keeps the plain `javac` build dependency-free and makes parsing behaviour explainable in the interview | Implemented and covered by parser tests |
| A-11 | Programme-specific and exceptional rules outside the implemented subset return a manual-review/unsupported result | Prevents false claims of full regulatory coverage | Document every unsupported case |
| A-12 | Participation type is recorded per result and validated against the handbook grade restrictions; capped repeats retain the uncapped grade for audit | Participation type changes which grades may be awarded and whether a grade is capped | Verify all participation-type edge cases against SP 3.2.2.5 |
| A-13 | Award eligibility and degree classification are not implemented | Not required by the brief; reduces scope | No |
| A-14 | For the minimum-standard check, required curriculum modules in a programme part/year are treated as due up to and including the latest semester with an approved result in that academic year. A required module with no approved result by that point is deficient | Provides a practical interpretation of “prescribed modules to date” without treating future-semester modules as already due | Confirm with the detailed Student Handbook and programme calendar |
| A-15 | `DepartmentRepository` is included because the domain model and `departments.csv` both define departments; `ProgrammeRepository` separately reads programme-module mappings and year weights | Keeps department persistence explicit and resolves the CRC/design mismatch | Implemented |
| A-16 | Repositories expose `findAll()`, `findById(String)` and `save(T)`; result attempts are append-only when each attempt has a unique result ID | Gives service classes a stable storage contract | Implemented |
| A-17 | `ResultService` checks that the student, programme and module exist, the student is registered for that programme year, the attempt is new, the module is in that year's curriculum and the grade suits the participation type. Capped repeats are stored with their uncapped grade, but the cap itself is not validated | Keeps result entry simple for this release; the grade/participation rules still apply | No |

## 4. Important QCA limitation

The supplied Handbook formula refers to the separate Student Handbook section “Calculating QCA” for a detailed explanation of cumulative and semester QCA. That companion explanation was not supplied. Until it is checked, implementation choices around non-quality hours, repeat attempts and weighting beyond the examples in SP 3.3.1.2 must remain explicit assumptions and must be covered by tests.

## 5. Explicit exclusions

The following are excluded from this release:

- Award eligibility and degree classification (First, 2.1, 2.2, Third), including the taught master's dissertation requirement and Part 2 award weighting.
- Progression options (annual repeats, link-in repeats, repeat semester/year, termination) and examination-board decisions.
- Research master's, PhD, Structured PhD and professional doctorate progression, which uses Research Review Panels and research-specific status grades rather than taught QCA progression.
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
| Academic classification thresholds | First 3.30; 2.1 2.90; 2.2 2.50; Third 2.00 | MS 2.6.2 and 2.7.5 |
| Bachelor's/diploma/certificate eligibility | Complete programme requirements, final cumulative QCA ≥ 2.00 and full credits, subject to programme-specific rules | MS 2.6.1 |
| Taught master's eligibility | Complete programme requirements, dissertation grade at least C3, final cumulative QCA ≥ 2.00 and full credits | MS 2.7.1 |
| Part 2 award weighting | Where Part 2 has more than two years, relative weighting 1:2:2 for Part 2 Years 1, 2 and 3 | MS 2.6.3 |
| QCA formula | Sum QCS divided by sum attempted hours minus sum non-Q hours; QCS = QPV × module credit value | SP 3.3.1.2 |
| Programme year weighting | Programme years have weighting factors; handbook gives the three-year Part 2 example of 1, 2, 2 | SP 3.3.1.2 |
| Autumn progression | Critical review only for students due to start placement in Spring; up to two Autumn modules for annual repeats (excluding I); residual QCA ≥ 2.00 for annual-repeat eligibility | SP 3.3.5 |
| Spring progression | All students critically reviewed; up to four annual-repeat modules in any two-semester academic year; residual QCA ≥ 2.00 for annual-repeat eligibility | SP 3.3.6 |
| After annual repeats | Up to two deficient or compensating-fail modules in one semester on a link-in basis, or repeat semester/year, or enrolment termination | SP 3.3.7 |
| Board authority | Faculty Examination Boards decide within marginal limits and recommend cases outside those limits; Academic Council Grading Committee confirms/amends decisions | SP 3.3.2 and AR 1.5.2 |

## 2. Administrative grades

The handbook lists EX, R, G, I, I2, M, RE, X, Y and W as administrative grades/statuses. They must not be represented as ordinary numeric academic grades. Their QPV is blank/not applicable. The `grade_scale.csv` file records their transcript meaning and explicit calculation treatment.

## 3. Project decisions (not claims about UL policy)

| # | Assumption / decision | Reason | Validation needed |
|---|---|---|---|
| A-01 | First release supports undergraduate taught and taught postgraduate programmes only | User selected the taught UG + taught PG scope; keeps first release achievable | No |
| A-02 | Programme-specific rules are configuration/strategy data, not hard-coded by degree name | Programmes differ in structure and exceptions | Validate each sample programme configuration |
| A-03 | A student's result attempt is append-only; repeat attempts do not overwrite prior attempts | Preserves audit history | Confirm transcript display policy for repeat cases |
| A-04 | Only approved results appear as confirmed results on a transcript; provisional results are clearly labelled or withheld | Avoids presenting unapproved results as final | Confirm CLI workflow |
| A-05 | P/N and administrative grades with no QPV require explicit non-quality-hour treatment and are not converted to QPV 0.00 | A missing QPV is not the same as a fail with QPV 0.00 | Check detailed Student Handbook QCA guidance |
| A-06 | QCA year weights are stored per programme, part and year; no universal weight is assumed | Handbook says programme-year factors vary | Configure representative programme fixtures |
| A-07 | `BigDecimal` is used for QPV/QCA and one documented rounding policy is applied at display/calculation boundaries | Avoid binary floating-point errors | Choose scale/rounding mode before implementation |
| A-08 | ProgressionService produces recommendations; a Department/Board user records the final decision separately | Board decisions include discretion | No automatic final decision |
| A-09 | Role selection in the local CLI is a demonstration only, not authentication | Login/security protocol is not specified in the project brief | Add authentication only if the project scope expands |
| A-10 | CSV parser must support standard quoting; a small parser may be written by the team, or a library may be used if dependencies are approved | `String.split` is not safe for general CSV | Choose after inspecting build/dependency constraints |
| A-11 | Programme-specific and exceptional rules outside the implemented subset return a manual-review/unsupported result | Prevents false claims of full regulatory coverage | Document every unsupported case |
| A-12 | Participation type is recorded per result and validated against the handbook grade restrictions; capped repeats retain the uncapped grade for audit | Participation type changes which grades may be awarded and whether a grade is capped | Verify all participation-type edge cases against SP 3.2.2.5 |

## 4. Important QCA limitation

The supplied Handbook formula refers to the separate Student Handbook section “Calculating QCA” for a detailed explanation of cumulative and semester QCA. That companion explanation was not supplied. Until it is checked, implementation choices around non-quality hours, repeat attempts and weighting beyond the examples in SP 3.3.1.2 must remain explicit assumptions and must be covered by tests.

## 5. Explicit exclusions

Research master's, PhD, Structured PhD and professional doctorate progression are excluded from release 1. The handbook's research progression process uses annual Research Review Panels, possible Research Confirmation, and research-specific status grades (G/NG/T/W); it is not a taught QCA progression algorithm. Do not apply the taught rules to research programmes.

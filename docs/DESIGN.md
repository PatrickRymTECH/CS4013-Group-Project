# Design notes
Work to be done this is just a template for now and is subject to change 

Everything below is a draft for the team to discuss. Nothing is decided until it is
recorded in section 5. Every member should be able to explain these decisions at the interview.

## 1. Requirements and actors


| Core feature | Student | Faculty | Department | Admin? |
|---|:-:|:-:|:-:|:-:|
| Add student(s) | | | | ✓ |
| Add programme | | | ✓ | ✓ |
| Add module | | | ✓ | ✓ |
| Register student on programme | | | | ✓ |
| Record module results | | ✓ | | |
| Calculate semester QCA | (via transcript) | ✓ | ✓ | |
| Calculate overall QCA | (via transcript) | ✓ | ✓ | |
| Generate transcript | own only | any student | any student | |
| Identify progression status | | | ✓ (exam board) | |

**To decide:**
- Does the spec's list of actors cover "add student" and "register student"? If not, add an
  Admin/Registry role, or let Department do it.
- Do users "log in"? The simplest option is a start menu: *"1) Student 2) Faculty 3) Department"*, then
  ask for an ID. A student can only see their own transcript. Faculty can only submit results for modules they teach.
- Does Faculty need a CSV file (`faculty.csv`) linking staff to the modules they teach?

## 2. Candidate classes

| Noun | Class or attribute? | Draft one-line responsibility |
|---|---|---|
| Student | Class | Knows a student's ID and name, and their registrations |
| Programme | Class (maybe abstract) | Knows its code, title, duration, department and module list. Decides progression rules? |
| Module | Class | Knows its code, title, credits and department |
| Department / School | Class or attribute? | Runs programmes and holds exam boards. A plain String is fine unless it has behaviour |
| Registration | Class | Links a student to a programme for one academic year and year of study |
| Result / ModuleResult | Class | One grade for one student in one module in one semester |
| Grade | Enum | Grade letter and its QPV (A1 = 4.0 ... F = 0.0). Could replace `grade_scale.csv` |
| QCA | Calculator class, not a stored value | Calculates QCA from a list of results (semester, year, overall) |
| Transcript | Class | Builds a formatted record of a student's results and QCAs |
| ExamBoard | Class | Goes through a programme's students and gives each a progression decision |
| ProgressionStatus / Decision | Enum | PROGRESS, REPEAT_MODULE, REPEAT_SEMESTER, REPEAT_YEAR, ... |
| Semester, academic year | Attributes | Probably just fields on Result/Registration |
| Level, type (UG/PG, taught/research) | Enum or subclass? | **The big decision, see section 3** |
| Award classification | Enum (extra feature) | FIRST, SECOND_ONE, SECOND_TWO, THIRD, PASS |


## 3. The four OO principles: where will the design show them?

### The big decision: how do programme types differ?
Option A: inheritance hierarchy**
```
abstract Programme
 ├── UndergraduateProgramme      (pass QCA 2.00, 4-year, award classes)
 ├── TaughtPostgraduateProgramme (different pass mark/awards)
 └── ResearchProgramme           (no module QCA, progress by review)
```
with abstract methods such as `getMinimumQca()`, `determineProgression(...)` and `classifyAward(...)`.
- Pro: shows inheritance, polymorphism and abstraction clearly in one place.
- Con: if the subclasses barely differ, it can look forced. Check the handbook for real differences.

**Option B: strategy interface**
```
interface ProgressionRule { ProgressionStatus evaluate(Student s, List<Result> r); }
 ├── UndergraduateProgressionRule
 ├── PostgraduateProgressionRule
 └── ...
```
`Programme` holds a `ProgressionRule`.
- Pro: more flexible, and a good OO talking point (composition over inheritance).
- Con: a bit more to explain.

**Option C: both.** A small Programme hierarchy plus pluggable rules (e.g. compensation as an
extra rule). This is probably the strongest answer if the team has the time.


## 4. CSV file layouts


| File | Columns |
|---|---|
| students.csv | studentId, firstName, lastName |
| programmes.csv | programmeCode, title, level, type, durationYears, department |
| modules.csv | moduleCode, title, credits, department |
| programme_modules.csv | programmeCode, yearOfStudy, semester, moduleCode, mandatory |
| registrations.csv | studentId, programmeCode, academicYear, yearOfStudy |
| results.csv | studentId, moduleCode, academicYear, semester, grade |
| grade_scale.csv | grade, qpv |


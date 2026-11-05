# Design notes

Analysis and OO design is worth 20 marks, and the interview asks you to justify
decisions. Use this page to record the thinking, not just the result. These are
prompts for the team to answer, not answers.

## 1. Requirements and actors
- Who uses the system (students, faculty, departments)? What can each do?
- Which of the 9 core features does each actor need?

## 2. Candidate classes
- List the nouns in the brief. Which are real classes, and which are just attributes?
- For each class, write its one-sentence responsibility.

## 3. The four OO principles: where will the design show them?
- **Encapsulation:** which data is private, and what is the public interface?
- **Inheritance:** what really "is-a" kind of something else? Programmes differ by level
  and type (undergraduate, postgraduate, taught, research), so is that a hierarchy?
- **Polymorphism:** which behaviour changes by type (for example QCA or progression
  rules) and could be called through one common type?
- **Abstraction:** which abstract classes or interfaces hide the differences?

## 4. CSV file layouts
The files in `data/` and their headers are a **proposal**. Change them freely, but
update `DataFilesTest.java` and this section when you do.

| File | Columns |
|---|---|
| students.csv | studentId, firstName, lastName |
| programmes.csv | programmeCode, title, level, type, durationYears, department |
| modules.csv | moduleCode, title, credits, department |
| programme_modules.csv | programmeCode, yearOfStudy, semester, moduleCode, mandatory |
| registrations.csv | studentId, programmeCode, academicYear, yearOfStudy |
| results.csv | studentId, moduleCode, academicYear, semester, grade |
| grade_scale.csv | grade, qpv |

Questions to settle: what is each file's key? How do you handle repeats (the same
student and module appearing in two academic years)? What happens on bad input?

## 5. Design decisions and why
Record each decision (what you chose, what you rejected, why).

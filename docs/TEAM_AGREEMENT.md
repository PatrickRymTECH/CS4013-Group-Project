# Team agreement

Fill this in at your first meeting, then keep it short and honest.

## Meetings
- Meet every 2 to 3 days (the brief suggests this). Day/time/place or call link:
- At each meeting, each person states: what I finished, what I'm doing next, what's blocking me.
- Someone writes the three lines per person into `docs/CONTRIBUTIONS.md` (see below).

## Git rules
- `main` always builds and passes `./scripts/test.sh`.
- Branch names: `feature/<short-name>` (e.g. `feature/semester-qca`), `docs/<name>`, `fix/<name>`.
- Open a pull request for every merge. At least one teammate reviews it.
- Commit messages: start with a verb, say what changed. Examples:
  `Add Module class with credit validation`, `Fix QCA rounding for 0-credit modules`.
- Commit at least a few times a week each. Several small commits beat one huge one.
- Turn on branch protection for `main` (Settings > Branches) so pull requests are required.

## Splitting the work
- Everyone owns real implementation code, plus a share of documentation and tests.
- Anyone should be able to explain any part of the system at the interview, including
  code they did not write. Swap reviews so people read each other's code.

## Disagreements and missed work
- If someone goes quiet for a week, message them, then talk to the lecturer early.
  Do not wait until the interview.

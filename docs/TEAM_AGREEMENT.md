# Team agreement
We have yet to work on team delegation as of writing this template

We have created a discord server to keep in touch with eachother and for online meetings, this is handy as we all are experienced in using discord.

We have agreed to use git and push/commit everything we do to the repo so there is a clear record of who does what, there is a git rules created below.

## Meetings
twice a week, ideally one in person and one online,
## Git rules
- `main` always builds and passes `./scripts/test.sh`.
- Branch names: `feature/<short-name>` (e.g. `feature/semester-qca`), `docs/<name>`, `fix/<name>`.
- Open a pull request for every merge. At least one teammate reviews it.
- Commit messages: start with a verb, say what changed. Examples:
  `Add Module class with credit validation`, `Fix QCA rounding for 0-credit modules`.
- Commit at least a few times a week each. Several small commits beat one huge one.
- Turn on branch protection for `main` (Settings > Branches) so pull requests are required.

## Meeting log

### 05/11/26, 19:00–21:00, online (Discord): first design meeting
Attendees: Patrick Rymarczyk, Sharwin Vishal Shah, Jo Eu Lim, Glade Sarash

We went through `DESIGN.md` together and:
1. Agreed the actors and how each chooses a role in the CLI.
2. Agreed the final class list and chose the approach for programme types (Option A, B or C).
3. Drafted a rough CRC card for each class, with everyone writing a couple.
4. Gave each person one area to own (model / storage / service / ui). Each owner writes the
   code **and tests** for their area and will explain it at the interview.
5. Chose the extra features we will implement.
6. Created GitHub issues for the first week's work.




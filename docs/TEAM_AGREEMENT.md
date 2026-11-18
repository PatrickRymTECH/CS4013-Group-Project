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


### 14/11/26, 19:00–21:00, online (Discord): House keeping
Attendees: Patrick Rymarczyk, Sharwin Vishal Shah, Jo Eu Lim, Glade Sarash

In this meeting we discussed how we are going to complete this project, since now we have the main skeleton for most of the write up
and the new genai policy looked at thoroughly we are now confidently ready to work together and make a final push into completion.

The last week we all had another project to complete and with that now submitted our scheduales are cleared to make this our main priority,

we will have a meeting on monday where we will get started on code and CRC cards along with filling missing sections and updating all the write up files

### 15/11/26 7-10 online(discord): Project development
Attendees: Patrick Rymarczyk, Sharwin Vishal Shah, Jo Eu Lim, Glade Sarash

We went through DESIGN.md together and reviewed the original project structure to establish what needed to be developed further. At this stage, the project mainly consisted of a basic Java CLI skeleton, draft design documentation, initial CRC cards and a small number of CSV files.

We discussed the different actors who would use the system and agreed how each user would select their role through the CLI. We also discussed the main classes required for the system and agreed on an approach for handling different programme types.

We started developing the CRC cards by identifying the responsibilities of each class and how the classes would interact with one another. Each person was assigned an area of responsibility: model, storage, service or UI. We agreed that each person would be responsible for writing the code and tests for their assigned area and explaining their work during the interview.

We also discussed the additional features we wanted to include and created GitHub issues to organise the first stage of development.

Following this meeting, the initial design was developed further. The original short DESIGN.md draft was expanded to document the system requirements, user roles, architecture, academic rules and proposed data structures. The CRC cards and assumptions documentation were also revised to provide a clearer foundation for implementation.

### 18/11/26 8-11 online(discord): futher project developement

Attendees: Patrick Rymarczyk, Sharwin Vishal Shah, Jo Eu Lim, Glade Sarash

In this meeting we discussed the progress made so far and how we were going to organise the remaining work. The original project contained the basic application skeleton and some initial documentation, but several important areas still needed to be developed in more detail before we could move towards implementing the main functionality.

We had made progress on the project documentation by expanding the system design, developing the CRC cards and documenting assumptions about the academic regulations. We also worked on defining the scope of the system, focusing on undergraduate taught programmes and taught postgraduate programmes, while leaving research programme progression outside the initial scope.

We further developed the proposed class structure and created a UML class diagram to show the relationships between the main classes.

The original CSV files were also reviewed and expanded. Additional sample data files were introduced for departments, progression reviews and programme-year weights, while the existing data files were updated to better match the revised design. DataFilesTest.java was updated to check the revised data files.

We also updated the README and help documentation to explain the project structure, academic rules and current development status. A GenAI usage record was added, and the team contribution documentation was updated to reflect the work being carried out.

The previous week, everyone had another project to complete. Now that this had been submitted, our schedules were clearer and we could make this project our main priority.

Although the design and supporting documentation had progressed considerably, we still needed to implement the main application functionality. We agreed that the next stage would focus on developing the actual Java classes, CSV reading and writing, and the tests for the individual components.







   






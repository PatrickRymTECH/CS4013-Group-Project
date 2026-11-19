# Team agreement
Team work delegation and work distribuation and balance now in team contributions excel doc

We have created a discord server to keep in touch with eachother and for online meetings, this is handy as we all are experienced in using discord.

We have agreed to use git and push/commit everything we do to the repo so there is a clear record of who does what, there is a git rules created below.

## Meetings
twice a week, ideally one in person and one online,
## Git rules
- `main` always builds and passes `./scripts/test.sh`.
- Commit messages: start with a verb, say what changed. Examples:
  `Add Module class with credit validation`, `Fix QCA rounding for 0-credit modules`.
- Commit at least a few times a week each. Several small commits beat one huge one.
- Turn on branch protection for `main` (Settings > Branches) so pull requests are required.

## Meeting log

### 05/11/26, 19:00–21:00, online (Discord): first design meeting
Attendees: Patrick Rymarczyk, Sharwin Vishal Shah, Jo Eu Lim, Glade Sarash

We went through DESIGN.md together and:

Agreed on the system actors and how each user would select their role through the CLI.

Discussed and agreed on the final class list and the approach to handling different programme types (Option A, B or C).

Started drafting CRC cards for the proposed classes, with each member contributing to the initial cards.

Assigned each member an area of responsibility: model, storage, service or UI. Each member would be responsible for developing and testing their assigned area and explaining their work during the interview.

Selected the additional features we intended to implement.

Created GitHub issues to organise the initial development tasks.

The meeting established the initial design direction and divided responsibilities between the team members.


### 14/11/26, 19:00–21:00, online (Discord): House keeping
We went through DESIGN.md together and:

Agreed on the system actors and how each user would select their role through the CLI.

Discussed and agreed on the final class list and the approach to handling different programme types (Option A, B or C).

Started drafting CRC cards for the proposed classes, with each member contributing to the initial cards.

Assigned each member an area of responsibility: model, storage, service or UI. Each member would be responsible for developing and testing their assigned area and explaining their work during the interview.

Selected the additional features we intended to implement.

Created GitHub issues to organise the initial development tasks.

The meeting established the initial design direction and divided responsibilities between the team members.

14/11/26, 19:00–21:00, online (Discord): Project planning and coordination

Attendees: Patrick Rymarczyk, Sharwin Vishal Shah, Jo Eu Lim and Glade Sarash.

We discussed how we would organise the remaining work and bring the project towards completion.

At this stage, we had developed the main structure of the documentation. We had also reviewed the new GenAI policy and considered its implications for the project and its documentation.

During the previous week, all four members had been working on another project. With that project now submitted, everyone's schedules were clearer, allowing us to make the CS4013 project our main priority.

We agreed to hold another meeting on Monday, 16 November, to begin the next stage of work. This would involve progressing the code and CRC cards, completing missing documentation sections and updating the existing project files.

### 15/11/26 7-10 online(discord): Project development
Attendees: Patrick Rymarczyk, Sharwin Vishal Shah, Jo Eu Lim, Glade Sarash

We reviewed the existing project structure alongside the CS4013 project brief and the UL 2026/27 Handbook to establish the requirements and constraints that would shape the system.

We identified the three main user groups and discussed the academic information the system would need to manage. We also considered the relevant academic regulations and the distinction between system-generated progression recommendations and formal decisions made by examination boards.

We discussed the overall system architecture and established that a layered design would be appropriate. We also agreed that the first release should focus on taught programmes, with unresolved academic-rule assumptions documented separately rather than treated as confirmed requirements.

Following this meeting, the initial design documentation was developed further to provide a clearer foundation for the implementation stage.

Following this meeting, the initial design was developed further. The original short DESIGN.md draft was expanded to document the system requirements, user roles, architecture, academic rules and proposed data structures. The CRC cards and assumptions documentation were also revised to provide a clearer foundation for implementation.

### 18/11/26 8-11 online(discord): futher project developement

We continued developing and refining the system design, focusing on the scope of the project and the academic rules that would need to be represented.

We confirmed that the system would support undergraduate taught programmes and taught postgraduate programmes. We also reviewed the domain model and discussed how grades, QCA calculations, progression recommendations and award classifications should be represented.

We worked on clarifying the responsibilities of the different classes and how they would interact within the proposed architecture. We also considered the CSV data structures required to support the system and the assumptions that still needed to be documented.

The meeting helped establish a more detailed design that could guide implementation and testing. Following the meeting, the design documentation, CRC cards, UML diagram, help files and sample data structures were updated to reflect the agreed direction.

The project test script was also run successfully after the sample CSV schemas, fixtures and associated smoke test had been updated.







   







# Team agreement

Team work delegation, distribution and contribution balance are documented in the team contributions Excel spreadsheet. Individual contribution percentages should only be entered once they have been agreed upon and accurately reflect the work completed by each member.

We have created a Discord server to keep in touch with each other and hold online meetings. This is convenient because all team members are familiar with using Discord.

We have agreed to use Git and commit and push our work to the repository so there is a clear record of project changes and contributions. The following Git rules have been agreed upon.

## Meetings

The team aims to meet twice a week, ideally with one in-person meeting and one online meeting. These are preferred arrangements rather than fixed requirements, and meeting frequency or format may vary depending on members' availability and project workload. Additional meetings may be arranged when necessary.

## Git rules

- `main` should always build and pass `./scripts/test.sh`.
- All team members commit and push their work directly to the shared `main` branch.
- Members should pull the latest changes before starting work and before pushing their own changes to reduce the risk of conflicts.
- Commit messages should start with a verb and clearly describe what changed. Examples:
  - `Add Module class with credit validation`
  - `Fix QCA rounding for 0-credit modules`
- Each member should commit at least a few times a week. Several small commits are preferable to one large commit.

## Meeting log

### 05/11/26, 19:00–21:00, online (Discord): First design meeting

**Attendees:** Patrick Rymarczyk, Sharwin Vishal Shah, Jo Eu Lim and Glade Sarash.

We went through `DESIGN.md` together and:

1. Agreed on the system actors and how each user would select their role through the CLI.
2. Discussed and agreed on the final class list and the approach to handling different programme types (Option A, B or C).
3. Started drafting CRC cards for the proposed classes, with each member contributing to the initial cards.
4. Assigned each member an area of responsibility: model, storage, service or UI. Each member would be responsible for developing and testing their assigned area and explaining their work during the interview.
5. Selected the additional features we intended to implement.
6. Created GitHub issues to organise the initial development tasks.

The meeting established the initial design direction and divided responsibilities between the team members.

### 14/11/26, 19:00–21:00, online (Discord): Project planning and coordination

**Attendees:** Patrick Rymarczyk, Sharwin Vishal Shah, Jo Eu Lim and Glade Sarash.

We discussed how we would organise the remaining work and bring the project towards completion.

At this stage, we had developed the main structure of the documentation. We had also reviewed the new GenAI policy and considered its implications for the project and its documentation.

During the previous week, all four members had been working on another project. With that project now submitted, everyone's schedules were clearer, allowing us to make the CS4013 project our main priority.

We agreed to resume development during the following week, focusing on the code, CRC cards, missing documentation sections and updates to the existing project files.

### 15/11/26, 19:00–22:00, online (Discord): Requirements analysis and initial design planning

**Attendees:** Patrick Rymarczyk, Sharwin Vishal Shah, Jo Eu Lim and Glade Sarash.

We reviewed the existing project structure alongside the CS4013 project brief and the UL 2026/27 Handbook to establish the requirements and constraints that would shape the system.

We identified the three main user groups and discussed the academic information the system would need to manage. We also considered the relevant academic regulations and the distinction between system-generated progression recommendations and formal decisions made by examination boards.

We discussed the overall system architecture and established that a layered design would be appropriate. We also agreed that the first release should focus on taught programmes, with unresolved academic-rule assumptions documented separately rather than treated as confirmed requirements.

Following this meeting, the initial design documentation was developed further to provide a clearer foundation for the implementation stage. The original short `DESIGN.md` draft was expanded to document the system requirements, user roles, architecture, academic rules and proposed data structures. The CRC cards and assumptions documentation were also revised to provide a clearer foundation for implementation.

### 18/11/26, 20:00–23:00, online (Discord): Further project development

**Attendees:** Patrick Rymarczyk, Sharwin Vishal Shah, Jo Eu Lim and Glade Sarash.

We continued developing and refining the system design, focusing on the scope of the project and the academic rules that would need to be represented.

We confirmed that the system would support undergraduate taught programmes and taught postgraduate programmes. We also reviewed the domain model and discussed how grades, QCA calculations, progression recommendations and award classifications should be represented.

We worked on clarifying the responsibilities of the different classes and how they would interact within the proposed architecture. We also considered the CSV data structures required to support the system and the assumptions that still needed to be documented.

The meeting helped establish a more detailed design that could guide implementation and testing. Following the meeting, the design documentation, CRC cards, UML diagram, help files and sample data structures were updated to reflect the agreed direction.

The project test script was also run successfully after the sample CSV schemas, fixtures and associated smoke test had been updated.

### 21/11/26, 13:00-15:00, online (Discord): Project reworks and scope cuts

**Attendees:**  Patrick Rymarczyk, Sharwin Vishal Shah, Jo Eu Lim and Glade Sarash.

This point marks the end of the "prep" or structre part of the project and we are ready to code starting monday. However after debrief we have decided that we are trying to acomplish more than we could do ourselfs, and decided to cut the scope of the project and delegate our time into less good quality code rather than more bad quality code

changes

Gone: award classification, progression recommendations and board decisions.
Kept: the minimum-standard check (QCA ≥ 2.00 plus all prescribed credits), which the brief requires.
Postgraduate: stays as a small subclass. Programme is now abstract, with UndergraduateProgramme (QCA weighted by year) and PostgraduateProgramme (unweighted).



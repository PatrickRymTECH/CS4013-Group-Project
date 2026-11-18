# Generative AI log (working record)

The official forms are in `docs/templates/GroupProjectGenAIPolicyV1.pdf` (appendix). This
file mirrors their structure so you can fill them in accurately at the end. It does **not**
replace the official forms.

## What the policy requires

| Part | Who | What |
|---|---|---|
| **A** Group AI Usage Statement | The team, once, **max one page** | AI tools used; purposes; project components influenced by AI; how outputs were verified |
| **B** Individual AI Usage Declaration | Each member | Tools; approximate frequency; tasks; reflection on how AI helped; outputs you rejected, corrected or modified |
| **C** Significant Prompt Log | Each member | Only prompts that **materially influenced** a design, implementation, testing or documentation decision |

Key rules from the policy:

- The project is designed for **AI Assessment Scale Level 3: AI assists specific tasks, the student evaluates and modifies.**
- Do not submit AI-generated work you do not understand, or present it as solely your own.
- Do not fabricate evidence (test results, meeting records, development activity) with AI.
- **Do not use AI to write your individual reflection.** Part B's reflection must be yours.
- Routine syntax, API or minor-debugging prompts do not need logging.
- Everything must be explainable in the interview.

## Part A working notes (group)

| Item | Notes (agree as a team) |
|---|---|
| AI tools used | |
| Main purposes of use | |
| Components influenced by AI | Repo scaffold (folder layout, build/test scripts, CI, docs templates, CSV headers and sample data, `Main.java` menu skeleton) was AI-generated. |
| How AI outputs were verified | |

## Significant AI-assisted contributions (individual, one table per member)

| Artefact | Nature of AI assistance | Changes made by student | Validation method |
|---|---|---|---|
| e.g. `Student.java` | Initial class skeleton | Added validation and exception handling | Unit testing and code review |

## Part C prompt log (individual: copy this block per member)

**Member:** ____________

| Date | Prompt | How output was used | Modifications made | Outcome (Accepted / Partially accepted / Rejected) |
|---|---|---|---|---|
| | | | | |

## Part B working notes (individual: write your own, do not use AI for the reflection)

- Tools used:
- Approximate frequency:
- Tasks supported by AI:
- How AI improved my work:
- Outputs I modified or rejected:

## Running log (every use as it happens)

| Date | Team member | Tool | What I asked for | What I used or changed | How I checked it |
|---|---|---|---|---|---|
| 05/11/26|Patrick Rymarczyk | Claude | Solve a very inconvenient conflict between versions pushed from IntelliJ on my laptop and on my pc |I used the combined structure of the two, However claude decied to implement some of its own changed to my own templates and structre I initially created which was very annoying to go over everything and fix what i already had done. |I checked that the structre runs on IntelliJ and every part of the our desired project layout was included and nothing was leftout between the two version, claude messed up a lot of the markdown files, I had to fix most of the formatting whithin them directly on github, i check every single file in the repo very clearly and mainly just implemented what i had already done in the first version( the version i combined with the repo)|
| 17/11/26|Patrick Rymarczyk | Claude | I ask claude to update the GENAI_LOG and CONTRIBUTIONs with the new genai policy given to us and update them according to the policy |I used the updated versions of the | Everyone should read and change parts of it before the interview |

# How to run the application

Since the initial file conflift I created this to make it easier for team members to load the repo into their IDE, preferably intelliJ, Conflicts also are common as we are all using a different operating system, a mix of windows mac and linux.

## Requirements
- Java JDK 17 or newer (`java -version` and `javac -version` should both work)

## Build and run
From the project folder:

- macOS / Linux / Git Bash: `./scripts/run.sh`
- Windows (cmd): `scripts\run.bat`

Always run from the project root so the program finds the `data/` folder.

## Using IntelliJ IDEA
IDE settings are personal and are not committed, so each team member sets this up once after cloning:

1. Open the project folder (File > Open).
2. Right-click `src/main/java` > Mark Directory as > **Sources Root**.
3. Right-click `src/test/java` > Mark Directory as > **Test Sources Root**.
4. Run `Main`. In its run configuration, keep the working directory as the project root
   so the program can find the `data/` folder.

## Using the menu
Type the number of an option and press Enter. Type `0` to exit.

(Describe each menu option and the expected input here once it is implemented.)

## Data files
CSV files live in `data/`. (Describe each file and its columns once the layouts are final.)

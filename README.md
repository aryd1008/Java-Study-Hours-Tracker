# Java Study Hours Tracker

A simple Java program that helps students track how much time they spend studying each week.

## The Problem

As a college student, I sometimes find it hard to keep track of how much time I spend studying different subjects. This program helps students organize their study sessions and understand their study habits.

## How It Works

The program lets users enter a subject, date and study duration in minutes. It saves each session in a CSV file. It reads that file to calculate the current week's total study hours and hours for each subject. The weekly goal feature lets users enter a target in whole hours and check how much time remains. Weeks start on Monday. Subject names are case-sensitive.

![System diagram](docs/system-diagram.svg)

## Tech Stack

- Java (JDK 21 tested)
- Java standard library: Scanner, ArrayList, java.io and java.time
- CSV file storage
- Visual Studio Code, Git and GitHub

## Setup

1. Install a Java Development Kit (JDK 21 recommended) and Git.
2. Open a terminal and check that `java -version`, `javac -version` and `git --version` work.
3. Run these commands:

```bash
git clone https://github.com/aryd1008/Java-Study-Hours-Tracker.git
cd Java-Study-Hours-Tracker
javac StudyHoursTracker.java
java StudyHoursTracker
```

No external libraries are needed. The program creates sessions.csv automatically when the first session is saved.

### Example

Use today's date in YYYY-MM-DD format so the session counts toward this week.

```text
Study Hours Tracker
1. Log study session
2. View weekly statistics
3. Check weekly study goal
4. Exit
Enter choice: 1
Enter subject: CS180
Enter date (YYYY-MM-DD): [today's date]
Enter minutes studied: 120
Session saved!
```

Select option 2:

```text
Weekly Statistics
CS180: 2.00 hours
Total: 2.00 hours
```

Select option 3 and enter a goal of 5 hours:

```text
Weekly Statistics
CS180: 2.00 hours
Total: 2.00 hours
3.00 hours left to reach your goal.
```

## Roadmap

- [x] Create a main menu
- [x] Collect and validate study session input
- [x] Save sessions to a CSV file
- [x] Read saved sessions
- [x] Calculate weekly and subject-wise totals
- [x] Add weekly study goal progress check (Schedule feature)
- [x] Update system diagram and README
- [ ] Add graphs showing study progress
- [ ] Export weekly summaries

## Demo

Video walkthrough link pending.

## Development Notes

The weekly goal is entered each time the user checks progress rather than being permanently stored. The weekly goal feature was developed on the weekly-goal branch and merged into main. The Java code was assisted by ChatGPT and tested locally in an execution environment; the fresh GitHub clone test and personal video walkthrough remain to be completed.

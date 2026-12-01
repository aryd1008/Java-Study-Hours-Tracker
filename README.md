# Java Study Hours Tracker

A simple Java program to keep track of study hours.

## The Problem

I sometimes lose track of how much time I spend studying each subject. I made this project to help keep track of that.

## How It Works

The user enters the subject, date and minutes studied. The program saves this information in a CSV file and calculates the study hours for the week. The user can also check if they have reached their weekly goal.

[System diagram](docs/system-diagram.svg)

## Tools Used

Java (Scanner, ArrayList, java.io and java.time), CSV files, VS Code and GitHub.

## How to Run

Install Java (JDK 21 or newer) and Git. Open the terminal and run:

```bash
git clone https://github.com/aryd1008/Java-Study-Hours-Tracker.git
cd Java-Study-Hours-Tracker
javac StudyHoursTracker.java
java StudyHoursTracker
```

## Example

Enter CS180 as the subject, today's date (YYYY-MM-DD) and 120 minutes. Select option 2 to see the weekly statistics.

```text
CS180: 2.00 hours
Total: 2.00 hours
```

## Roadmap

- [x] Main menu
- [x] Log study sessions and check inputs
- [x] Save and read sessions
- [x] Weekly statistics
- [x] Weekly study goal (Schedule feature)
- [ ] Graphs for study progress
- [ ] Save weekly summaries

## AI Assistance

I used ChatGPT to understand date and time concepts that were not covered in CS180 and for help implementing them in my project.

## Demo

https://youtu.be/cFpYtUhzNXs



# Assignment Deadline Tracker

A Java command-line application for organizing assignments, tracking deadlines, and managing coursework.

## The Problem

As a college student, I have assignments from several courses with different deadlines. Keeping track of what is due, what I have completed, and what is overdue can become difficult.

I wanted to build a simple application that keeps all this information in one place without requiring an internet connection or complicated software.

## How It Works

The program uses an interactive command-line menu to let users add, view, complete, and filter assignments.

Each assignment is represented by an Assignment object containing its name, course, due date, and completion status.

An ArrayList stores the assignments while the program is running. Assignments are sorted by their deadlines and saved to a local text file so that they can be loaded the next time the program starts.

### System Diagram

![System Diagram](system-diagram.png)

### Project Structure

- `Main.java` - Menu, user input, sorting, filtering, and file handling.
- `Assignment.java` - Assignment fields and methods.
- `assignments.txt` - Automatically generated local storage file.
- `test.ps1` - Automated integration tests.
- `system-diagram.png` - System architecture diagram.
- `eisenhower-matrix.pdf` - Original project planning document.
- `.gitignore` - Excludes compiled files and local assignment data.

## Tech Stack

| Technology | Purpose |
| --- | --- |
| Java | Programming language |
| ArrayList | Assignment storage in memory |
| LocalDate | Deadline management |
| Comparator | Sorting assignments |
| Scanner | Reading user input |
| Java File I/O | Reading and writing assignment data |
| Plain text file | Persistent data storage |
| PowerShell | Automated testing |
| Git and GitHub | Version control |
| Visual Studio Code | Development environment |

The application uses Java's standard library and does not require external dependencies.

## Getting Started

### Prerequisites

- Java Development Kit (JDK)
- Git

This project was developed and tested using JDK 27.

Check that Java and Git are installed:

```bash
java -version
javac -version
git --version
```

### Installation

1. Clone the repository:

```bash
git clone https://github.com/skyecelestial00-cyber/assignment-deadline-tracker.git
```

2. Navigate to the project directory:

```bash
cd assignment-deadline-tracker
```

3. Compile the Java files:

```bash
javac Main.java Assignment.java
```

4. Run the application:

```bash
java Main
```

The `assignments.txt` file is created automatically when assignment data is saved.

## Example Usage

### Main Menu

```text
================================
   ASSIGNMENT DEADLINE TRACKER
================================
1. Add assignment
2. View assignments
3. Mark assignment as completed
4. View upcoming assignments
5. View overdue assignments
6. Filter assignments by course
7. Filter assignments by status
8. Exit
Enter your choice:
```

### Adding an Assignment

```text
Enter your choice: 1
Enter assignment name: Homework 8
Enter course name: MA162
Enter due date (YYYY-MM-DD): 2026-12-01
Assignment added successfully!
```

### Viewing Assignments

```text
Enter your choice: 2

--- ALL ASSIGNMENTS ---
1. Homework 8 | Course: MA162 | Due: 2026-12-01 | Status: Pending
```

### Filtering by Course

```text
Enter your choice: 6
Enter course name: MA162

--- ASSIGNMENTS FOR MA162 ---
Homework 8 | Course: MA162 | Due: 2026-12-01 | Status: Pending
```

## Testing

I tested the application using a fresh clone of the repository and a PowerShell script that automates user input and checks the program's output.

The tests cover assignment creation, sorting, completion, file persistence, filtering, and invalid inputs.

Results:

- Tests passed: 19
- Tests failed: 0

To run the tests on Windows, use a fresh clone of the repository before running the application:

```powershell
powershell -NoProfile -ExecutionPolicy Bypass -File .\test.ps1
```

The script creates test assignments and requires that no existing `assignments.txt` file is present.

## Roadmap

### MVP

- [x] Create an interactive command-line menu.
- [x] Create the Assignment class.
- [x] Add assignments with a name, course, and due date.
- [x] Display assignments sorted by deadline.
- [x] Mark assignments as completed.
- [x] Save and load assignment data.
- [x] Display upcoming and overdue assignments.
- [x] Validate user input.
- [x] Test the application.

### Schedule - Future Features

- [x] Filter assignments by course or completion status.
- [ ] Add priority levels (high, medium, low).
- [ ] Generate weekly summaries of completed and pending assignments.

Assignment filtering was developed on a separate feature branch.

## Known Limitations

- Assignment data is stored locally and cannot be synchronized across devices.
- Assignments cannot currently be edited or deleted.
- Course filtering requires an exact course name but ignores capitalization.
- File storage is not protected against interrupted writes.


## Demo

[Watch the video walkthrough on YouTube](https://youtu.be/zFMHhG61XoY)


## Author

Avaneesh Khanapure

CS 193 - Purdue University

Fall 2026

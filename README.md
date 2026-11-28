
# Assignment Deadline Tracker

A Java-based command-line application that helps students organize assignments, track deadlines, and manage their academic workload.

## The Problem

College students often have assignments across multiple courses with different deadlines. Keeping track of these assignments manually can become difficult, especially when deadlines are close together.

I wanted to create a lightweight tool that allows students to manage their assignments in one place without requiring complicated software or an internet connection.

## How It Works

The application provides an interactive command-line menu through which users can add, view, complete, and filter assignments.

Each assignment is represented by an Assignment object containing its name, course, due date, and completion status.

Assignments are stored in an ArrayList while the application is running. Data is saved to a local text file and loaded automatically when the application starts.

### System Diagram

![System Diagram](system-diagram.png)

### Project Structure

- Main.java — Handles user interaction, sorting, filtering, and file storage.
- Assignment.java — Represents individual assignments and their properties.
- assignments.txt — Stores assignment data locally and is generated automatically.
- system-diagram.png — Original system architecture diagram.
- eisenhower-matrix.pdf — Original project planning document.
- .gitignore — Excludes compiled Java files and local assignment data.

## Tech Stack

| Technology | Purpose |
| --- | --- |
| Java | Core programming language |
| ArrayList | In-memory assignment storage |
| LocalDate | Deadline management |
| Comparator | Sorting assignments by deadline |
| Java File I/O | Persistent data storage |
| Scanner | Command-line input |
| Git and GitHub | Version control |
| Visual Studio Code | Development environment |

The project uses only Java's standard library and requires no external dependencies.

## Getting Started

### Prerequisites

- Java Development Kit (JDK)
- Git

The application was developed using JDK 27.

### Installation

Clone the repository:

```bash
git clone https://github.com/skyecelestial00-cyber/assignment-deadline-tracker.git
```

Navigate to the project directory:

```bash
cd assignment-deadline-tracker
```

Compile the Java files:

```bash
javac Main.java Assignment.java
```

Run the application:

```bash
java Main
```

The assignments.txt file will be created automatically when assignment data is saved.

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

## Features

- Add assignments with names, courses, and deadlines.
- View assignments sorted by due date.
- Mark assignments as completed.
- Automatically save and load assignment data.
- View incomplete assignments due within the upcoming seven-day window.
- Identify overdue assignments.
- Filter assignments by course.
- Filter assignments by completion status.
- Validate user input and date formats.

## Roadmap

### MVP

- [x] Create an interactive command-line menu.
- [x] Add assignments with a name, course, and due date.
- [x] Display assignments sorted by deadline.
- [x] Mark assignments as completed.
- [x] Save and load assignment data.
- [x] Display upcoming and overdue assignments.

### Schedule — V2.0+

- [x] Filter assignments by course or completion status.
- [ ] Add priority levels (high, medium, low).
- [ ] Generate weekly summaries of completed and pending assignments.

The filtering feature was developed on a separate Git branch before being merged into main.

## Known Limitations

- Assignment data is stored locally and is not synchronized across devices.
- Assignments cannot currently be edited or deleted.
- Course filtering requires an exact course name but ignores capitalization.
- File storage is not protected against interrupted writes.

## Demo

Video walkthrough: Coming soon.

## Author

Avaneesh Khanapure

CS 193 — Purdue University

Fall 2026

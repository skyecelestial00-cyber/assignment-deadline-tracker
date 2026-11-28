
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Comparator;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;

public class Main {
    private static final ArrayList<Assignment> assignments = new ArrayList<>();
    private static final String FILE_NAME = "assignments.txt";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        loadAssignments();

        while (running) {
            displayMenu();
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    addAssignment(scanner);
                    break;
                case "2":
                    viewAssignments();
                    break;
                case "3":
                    markAssignmentCompleted(scanner);
                    break;
                case "4":
                    viewUpcomingAssignments();
                    break;
                case "5":
                    viewOverdueAssignments();
                    break;
                case "6":
                    saveAssignments();
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }

            System.out.println();
        }

        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("================================");
        System.out.println("   ASSIGNMENT DEADLINE TRACKER");
        System.out.println("================================");
        System.out.println("1. Add assignment");
        System.out.println("2. View assignments");
        System.out.println("3. Mark assignment as completed");
        System.out.println("4. View upcoming assignments");
        System.out.println("5. View overdue assignments");
        System.out.println("6. Exit");
        System.out.print("Enter your choice: ");
    }

    private static void addAssignment(Scanner scanner) {
        System.out.print("Enter assignment name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter course name: ");
        String course = scanner.nextLine().trim();

        if (name.isEmpty() || course.isEmpty()) {
            System.out.println("Assignment and course names cannot be empty.");
            return;
        }

        // Pipes are reserved as separators in the storage file.
        if (name.contains("|") || course.contains("|")) {
            System.out.println("Names cannot contain the | character.");
            return;
        }

        System.out.print("Enter due date (YYYY-MM-DD): ");
        String dateInput = scanner.nextLine().trim();

        try {
            LocalDate dueDate = LocalDate.parse(dateInput);
            Assignment assignment = new Assignment(name, course, dueDate);
            assignments.add(assignment);

            saveAssignments();
            System.out.println("Assignment added successfully!");

        } catch (DateTimeParseException e) {
            System.out.println("Invalid date. Please use YYYY-MM-DD.");
        }
    }

    private static void viewAssignments() {
        if (assignments.isEmpty()) {
            System.out.println("No assignments found.");
            return;
        }

        // Show the nearest deadlines first.
        assignments.sort(Comparator.comparing(Assignment::getDueDate));

        System.out.println("\n--- ALL ASSIGNMENTS ---");

        for (int i = 0; i < assignments.size(); i++) {
            Assignment assignment = assignments.get(i);

            String status = assignment.isCompleted()
                    ? "Completed" : "Pending";

            System.out.println((i + 1) + ". "
                    + assignment.getName()
                    + " | Course: " + assignment.getCourse()
                    + " | Due: " + assignment.getDueDate()
                    + " | Status: " + status);
        }
    }

    private static void markAssignmentCompleted(Scanner scanner) {
        if (assignments.isEmpty()) {
            System.out.println("No assignments found.");
            return;
        }

        viewAssignments();
        System.out.print("Enter assignment number: ");

        try {
            int number = Integer.parseInt(scanner.nextLine().trim());

            if (number < 1 || number > assignments.size()) {
                System.out.println("Invalid assignment number.");
                return;
            }

            // Display numbering starts at 1, but indexes start at 0.
            Assignment assignment = assignments.get(number - 1);

            if (assignment.isCompleted()) {
                System.out.println("Assignment is already completed.");
                return;
            }

            assignment.markCompleted();
            saveAssignments();

            System.out.println("Assignment marked as completed!");

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
        }
    }

    private static void viewUpcomingAssignments() {
        LocalDate today = LocalDate.now();
        LocalDate nextWeek = today.plusDays(7);
        boolean found = false;

        assignments.sort(Comparator.comparing(Assignment::getDueDate));

        System.out.println("\n--- UPCOMING ASSIGNMENTS ---");

        for (Assignment assignment : assignments) {
            LocalDate dueDate = assignment.getDueDate();

            // Include incomplete assignments due within the next seven days.
            if (!assignment.isCompleted()
                    && !dueDate.isBefore(today)
                    && !dueDate.isAfter(nextWeek)) {

                System.out.println(assignment.getName()
                        + " | Course: " + assignment.getCourse()
                        + " | Due: " + dueDate);

                found = true;
            }
        }

        if (!found) {
            System.out.println("No upcoming assignments.");
        }
    }

    private static void viewOverdueAssignments() {
        LocalDate today = LocalDate.now();
        boolean found = false;

        assignments.sort(Comparator.comparing(Assignment::getDueDate));

        System.out.println("\n--- OVERDUE ASSIGNMENTS ---");

        for (Assignment assignment : assignments) {
            // Completed assignments should never appear as overdue.
            if (!assignment.isCompleted()
                    && assignment.getDueDate().isBefore(today)) {

                System.out.println(assignment.getName()
                        + " | Course: " + assignment.getCourse()
                        + " | Due: " + assignment.getDueDate());

                found = true;
            }
        }

        if (!found) {
            System.out.println("No overdue assignments.");
        }
    }

    private static void saveAssignments() {
        // Rewrite the file to preserve the latest assignment statuses.
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Assignment assignment : assignments) {
                writer.println(
                        assignment.getName() + "|"
                        + assignment.getCourse() + "|"
                        + assignment.getDueDate() + "|"
                        + assignment.isCompleted()
                );
            }

            if (writer.checkError()) {
                System.out.println("Error writing assignment data.");
            }

        } catch (IOException e) {
            System.out.println("Error saving assignments: " + e.getMessage());
        }
    }

    private static void loadAssignments() {
        File file = new File(FILE_NAME);

        // A missing file is normal on the first run.
        if (!file.exists()) {
            return;
        }

        try (Scanner reader = new Scanner(file)) {
            while (reader.hasNextLine()) {
                String line = reader.nextLine();
                String[] parts = line.split("\\|", -1);

                if (parts.length != 4) {
                    System.out.println("Skipping invalid assignment record.");
                    continue;
                }

                try {
                    String name = parts[0];
                    String course = parts[1];
                    LocalDate dueDate = LocalDate.parse(parts[2]);

                    if (!parts[3].equals("true")
                            && !parts[3].equals("false")) {
                        System.out.println("Skipping invalid completion status.");
                        continue;
                    }

                    Assignment assignment = new Assignment(name, course, dueDate);

                    if (Boolean.parseBoolean(parts[3])) {
                        assignment.markCompleted();
                    }

                    assignments.add(assignment);

                } catch (DateTimeParseException e) {
                    System.out.println("Skipping assignment with invalid date.");
                }
            }

        } catch (IOException e) {
            System.out.println("Error loading assignments: " + e.getMessage());
        }
    }
}

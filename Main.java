
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Comparator;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class Main {
    private static final ArrayList<Assignment> assignments = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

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
                    System.out.println("View upcoming assignments");
                    break;
                case "5":
                    System.out.println("View overdue assignments");
                    break;
                case "6":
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

        System.out.print("Enter due date (YYYY-MM-DD): ");
        String dateInput = scanner.nextLine().trim();

        try {
            LocalDate dueDate = LocalDate.parse(dateInput);
            Assignment assignment = new Assignment(name, course, dueDate);
            assignments.add(assignment);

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

            // Display numbering starts at 1, but ArrayList indexes start at 0.
            Assignment assignment = assignments.get(number - 1);

            if (assignment.isCompleted()) {
                System.out.println("Assignment is already completed.");
                return;
            }

            assignment.markCompleted();
            System.out.println("Assignment marked as completed!");

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
        }
    }
}

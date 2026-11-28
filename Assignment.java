
import java.time.LocalDate;

public class Assignment {
    private String name;
    private String course;
    private LocalDate dueDate;
    private boolean completed;

    public Assignment(String name, String course, LocalDate dueDate) {
        this.name = name;
        this.course = course;
        this.dueDate = dueDate;
        this.completed = false;
    }

    public String getName() {
        return name;
    }

    public String getCourse() {
        return course;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void markCompleted() {
        completed = true;
    }
}

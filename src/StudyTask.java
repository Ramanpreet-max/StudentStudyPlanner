
import java.time.LocalDate;

public abstract class StudyTask {

    private String taskName;
    private String subject;
    private LocalDate deadline;
    private boolean completed;

    public StudyTask(String taskName, String subject, LocalDate deadline) {
        this.taskName = taskName;
        this.subject = subject;
        this.deadline = deadline;
        this.completed = false;
    }

    public String getTaskName() {
        return taskName;
    }

    public String getSubject() {
        return subject;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void markCompleted() {
        completed = true;
    }

    public abstract void displayDetails();
}

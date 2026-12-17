
import java.time.LocalDate;

public class Assignment extends StudyTask {

    public Assignment(String taskName, String subject, LocalDate deadline) {
        super(taskName, subject, deadline);
    }

    @Override
    public void displayDetails() {

        System.out.println("Assignment: " + getTaskName());
        System.out.println("Subject: " + getSubject());
        System.out.println("Deadline: " + getDeadline());

        if (isCompleted()) {
            System.out.println("Status: Completed");
        } else {
            System.out.println("Status: Pending");
        }
    }
}


import java.time.LocalDate;

public interface TaskTracker {

    void addAssignment(Assignment assignment);

    void viewAssignments();

    void updateAssignment(int index, String taskName,
                          String subject, LocalDate deadline);

    void deleteAssignment(int index);

    void markAssignmentCompleted(int index);

    void searchAssignment(String keyword);
}


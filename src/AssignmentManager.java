
import java.util.ArrayList;
import java.time.LocalDate;

public class AssignmentManager implements TaskTracker {

    private ArrayList<Assignment> assignments;

    public AssignmentManager() {
        assignments = FileManager.loadAssignments();
    }

    @Override
    public void addAssignment(Assignment assignment) {
        assignments.add(assignment);
        FileManager.saveAssignments(assignments);
        System.out.println("Assignment added successfully!");
    }

    @Override
    public void viewAssignments() {

        if (assignments.isEmpty()) {
            System.out.println("No assignments found.");
            return;
        }

        for (int i = 0; i < assignments.size(); i++) {
            System.out.println("\nAssignment ID: " + (i + 1));
            assignments.get(i).displayDetails();
        }
    }

    @Override
    public void updateAssignment(int index, String taskName,
                                 String subject, LocalDate deadline) {

        if (index >= 0 && index < assignments.size()) {

            Assignment oldAssignment = assignments.get(index);

            Assignment updatedAssignment =
                    new Assignment(taskName, subject, deadline);

            if (oldAssignment.isCompleted()) {
                updatedAssignment.markCompleted();
            }

            assignments.set(index, updatedAssignment);

            FileManager.saveAssignments(assignments);

            System.out.println("Assignment updated successfully!");

        } else {
            System.out.println("Invalid assignment ID.");
        }
    }

    @Override
    public void deleteAssignment(int index) {

        if (index >= 0 && index < assignments.size()) {
            assignments.remove(index);
            FileManager.saveAssignments(assignments);
            System.out.println("Assignment deleted successfully!");
        } else {
            System.out.println("Invalid assignment ID.");
        }
    }

    @Override
    public void markAssignmentCompleted(int index) {

        if (index >= 0 && index < assignments.size()) {
            assignments.get(index).markCompleted();
            FileManager.saveAssignments(assignments);
            System.out.println("Assignment marked as completed!");
        } else {
            System.out.println("Invalid assignment ID.");
        }
    }

    @Override
    public void searchAssignment(String keyword) {

        boolean found = false;

        for (Assignment assignment : assignments) {

            if (assignment.getTaskName()
                    .toLowerCase()
                    .contains(keyword.toLowerCase())) {

                assignment.displayDetails();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching assignment found.");
        }
    }

    public ArrayList<Assignment> getAssignments() {
        return assignments;
    }
}


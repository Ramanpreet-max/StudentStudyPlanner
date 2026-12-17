
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        AssignmentManager manager = new AssignmentManager();

        DateTimeFormatter formatter = DateTimeFormatter
                .ofPattern("dd-MM-uuuu")
                .withResolverStyle(ResolverStyle.STRICT);

        boolean running = true;

        while (running) {

            System.out.println("\n================================");
            System.out.println("     STUDENT STUDY PLANNER");
            System.out.println("================================");
            System.out.println("1. Add Assignment");
            System.out.println("2. View Assignments");
            System.out.println("3. Update Assignment");
            System.out.println("4. Delete Assignment");
            System.out.println("5. Mark Assignment as Completed");
            System.out.println("6. Search Assignment");
            System.out.println("7. Exit");
            System.out.println("================================");

            System.out.print("Enter your choice: ");

            try {

                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {

                    case 1:
                        System.out.print("Enter assignment name: ");
                        String name = scanner.nextLine();

                        System.out.print("Enter subject: ");
                        String subject = scanner.nextLine();

                        LocalDate deadline = readDeadline(scanner, formatter);

                        Assignment assignment =
                                new Assignment(name, subject, deadline);

                        manager.addAssignment(assignment);
                        break;

                    case 2:
                        manager.viewAssignments();
                        break;

                    case 3:
                        System.out.print("Enter assignment ID to update: ");
                        int updateId = Integer.parseInt(scanner.nextLine());

                        System.out.print("Enter new assignment name: ");
                        String newName = scanner.nextLine();

                        System.out.print("Enter new subject: ");
                        String newSubject = scanner.nextLine();

                        LocalDate newDeadline = readDeadline(scanner, formatter);

                        manager.updateAssignment(
                                updateId - 1,
                                newName,
                                newSubject,
                                newDeadline
                        );
                        break;

                    case 4:
                        System.out.print("Enter assignment ID to delete: ");
                        int deleteId = Integer.parseInt(scanner.nextLine());

                        manager.deleteAssignment(deleteId - 1);
                        break;

                    case 5:
                        System.out.print("Enter assignment ID to complete: ");
                        int completeId = Integer.parseInt(scanner.nextLine());

                        manager.markAssignmentCompleted(completeId - 1);
                        break;

                    case 6:
                        System.out.print("Enter assignment name to search: ");
                        String keyword = scanner.nextLine();

                        manager.searchAssignment(keyword);
                        break;

                    case 7:
                        running = false;
                        System.out.println("Thank you for using Student Study Planner!");
                        break;

                    default:
                        System.out.println("Invalid choice. Please select 1 to 7.");
                }

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid number.");
            }
        }

        scanner.close();
    }

    public static LocalDate readDeadline(
            Scanner scanner, DateTimeFormatter formatter) {

        while (true) {

            System.out.print("Enter deadline (DD-MM-YYYY): ");
            String input = scanner.nextLine();

            try {
                return LocalDate.parse(input, formatter);

            } catch (DateTimeParseException e) {
                System.out.println("Invalid date! Please use DD-MM-YYYY.");
            }
        }
    }
}




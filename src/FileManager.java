
import java.io.*;
import java.util.ArrayList;
import java.time.LocalDate;

public class FileManager {

    private static final String FILE_NAME = "assignments.txt";

    public static void saveAssignments(ArrayList<Assignment> assignments) {

        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {

            for (Assignment assignment : assignments) {

                writer.println(
                        assignment.getTaskName() + "," +
                                assignment.getSubject() + "," +
                                assignment.getDeadline() + "," +
                                assignment.isCompleted()
                );
            }

            System.out.println("Assignments saved successfully!");

        } catch (IOException e) {

            System.out.println("Error saving assignments: " + e.getMessage());
        }
    }

    public static ArrayList<Assignment> loadAssignments() {

        ArrayList<Assignment> assignments = new ArrayList<>();

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return assignments;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] details = line.split(",");

                if (details.length == 4) {

                    Assignment assignment = new Assignment(
                            details[0],
                            details[1],
                            LocalDate.parse(details[2])
                    );

                    if (Boolean.parseBoolean(details[3])) {
                        assignment.markCompleted();
                    }

                    assignments.add(assignment);
                }
            }

        } catch (IOException | java.time.format.DateTimeParseException e) {

            System.out.println("Error loading assignments: " + e.getMessage());
        }

        return assignments;
    }
}

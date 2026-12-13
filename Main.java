import java.io.IOException;
import java.util.List;
import java.util.Scanner;

/**
 * Console menu for the Student Record System.
 */
public class Main {
    private static final Scanner in = new Scanner(System.in);
    private static final StudentManager manager = new StudentManager("students.csv");

    public static void main(String[] args) {
        try {
            int loaded = manager.load();
            if (loaded > 0) {
                System.out.println("Loaded " + loaded + " student record(s).");
            }
        } catch (IOException e) {
            System.out.println("Could not load saved data: " + e.getMessage());
        }

        while (true) {
            printMenu();
            int choice = readInt("Enter choice: ");
            try {
                switch (choice) {
                    case 1 -> addStudent();
                    case 2 -> addMarks();
                    case 3 -> viewStudent();
                    case 4 -> listAll();
                    case 5 -> searchByName();
                    case 6 -> updateStudent();
                    case 7 -> deleteStudent();
                    case 8 -> showRanking();
                    case 0 -> {
                        saveData();
                        System.out.println("Goodbye!");
                        return;
                    }
                    default -> System.out.println("Invalid choice, try again.");
                }
            } catch (StudentNotFoundException | IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n===== STUDENT RECORD SYSTEM =====");
        System.out.println("1. Add student");
        System.out.println("2. Add / update marks");
        System.out.println("3. View student report");
        System.out.println("4. List all students");
        System.out.println("5. Search by name");
        System.out.println("6. Update student details");
        System.out.println("7. Delete student");
        System.out.println("8. Show ranking (by average)");
        System.out.println("0. Save and exit");
    }

    private static void addStudent() {
        int id = readInt("Student ID: ");
        String name = readLine("Name: ");
        String course = readLine("Course: ");
        manager.addStudent(new Student(id, name, course));
        saveData();
        System.out.println("Student added.");
    }

    private static void addMarks() throws StudentNotFoundException {
        Student s = manager.findById(readInt("Student ID: "));
        int count = readInt("How many subjects? ");
        for (int i = 1; i <= count; i++) {
            String subject = readLine("Subject " + i + " name: ");
            double mark = readDouble("Marks for " + subject + " (0-100): ");
            s.setMark(subject, mark);
        }
        saveData();
        System.out.println("Marks saved.");
    }

    private static void viewStudent() throws StudentNotFoundException {
        Student s = manager.findById(readInt("Student ID: "));
        System.out.println(s.generateReport());
    }

    private static void listAll() {
        List<Student> all = manager.getAll();
        if (all.isEmpty()) {
            System.out.println("No students yet.");
            return;
        }
        for (Student s : all) {
            System.out.printf("%-5d %-20s %-12s Avg: %6.2f  Grade: %c%n",
                    s.getId(), s.getName(), s.getCourse(), s.getAverage(), s.getGrade());
        }
    }

    private static void searchByName() {
        List<Student> found = manager.searchByName(readLine("Enter name to search: "));
        if (found.isEmpty()) {
            System.out.println("No matching students.");
        } else {
            found.forEach(System.out::println);
        }
    }

    private static void updateStudent() throws StudentNotFoundException {
        Student s = manager.findById(readInt("Student ID: "));
        String name = readLine("New name (leave blank to keep \"" + s.getName() + "\"): ");
        if (!name.isBlank()) s.setName(name);
        String course = readLine("New course (leave blank to keep \"" + s.getCourse() + "\"): ");
        if (!course.isBlank()) s.setCourse(course);
        saveData();
        System.out.println("Student updated.");
    }

    private static void deleteStudent() throws StudentNotFoundException {
        manager.deleteStudent(readInt("Student ID to delete: "));
        saveData();
        System.out.println("Student deleted.");
    }

    private static void showRanking() {
        List<Student> ranking = manager.getRanking();
        if (ranking.isEmpty()) {
            System.out.println("No students yet.");
            return;
        }
        int rank = 1;
        for (Student s : ranking) {
            System.out.printf("#%d  %-20s Avg: %6.2f  Grade: %c%n", rank++, s.getName(), s.getAverage(), s.getGrade());
        }
    }

    private static void saveData() {
        try {
            manager.save();
        } catch (IOException e) {
            System.out.println("Warning: could not save data: " + e.getMessage());
        }
    }

    // ---------- Input helpers with validation ----------

    private static String readLine(String prompt) {
        System.out.print(prompt);
        return in.nextLine();
    }

    private static int readInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(readLine(prompt).trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            try {
                return Double.parseDouble(readLine(prompt).trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }
}

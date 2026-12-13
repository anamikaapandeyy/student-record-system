import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * Handles all operations on student records and saves them to a file.
 * Demonstrates: collections (ArrayList), exception handling, file I/O.
 */
public class StudentManager {
    private final List<Student> students = new ArrayList<>();
    private final String fileName;

    public StudentManager(String fileName) {
        this.fileName = fileName;
    }

    public void addStudent(Student s) {
        for (Student existing : students) {
            if (existing.getId() == s.getId()) {
                throw new IllegalArgumentException("A student with ID " + s.getId() + " already exists");
            }
        }
        students.add(s);
    }

    public Student findById(int id) throws StudentNotFoundException {
        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        throw new StudentNotFoundException(id);
    }

    public List<Student> searchByName(String keyword) {
        List<Student> result = new ArrayList<>();
        String key = keyword.toLowerCase();
        for (Student s : students) {
            if (s.getName().toLowerCase().contains(key)) {
                result.add(s);
            }
        }
        return result;
    }

    public void deleteStudent(int id) throws StudentNotFoundException {
        students.remove(findById(id));
    }

    public List<Student> getAll() {
        return Collections.unmodifiableList(students);
    }

    /** Returns students ranked by average, highest first. */
    public List<Student> getRanking() {
        List<Student> sorted = new ArrayList<>(students);
        Collections.sort(sorted);
        return sorted;
    }

    // ---------- File storage (CSV) ----------
    // Format per line: id,name,course,subject1:mark1;subject2:mark2

    public void save() throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (Student s : students) {
                StringBuilder marksPart = new StringBuilder();
                for (Map.Entry<String, Double> e : s.getMarks().entrySet()) {
                    if (marksPart.length() > 0) marksPart.append(';');
                    marksPart.append(clean(e.getKey())).append(':').append(e.getValue());
                }
                writer.write(s.getId() + "," + clean(s.getName()) + "," + clean(s.getCourse()) + "," + marksPart);
                writer.newLine();
            }
        }
    }

    public int load() throws IOException {
        if (!Files.exists(Path.of(fileName))) {
            return 0;
        }
        students.clear();
        int count = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) continue;
                String[] parts = line.split(",", -1);
                try {
                    Student s = new Student(Integer.parseInt(parts[0]), parts[1], parts[2]);
                    if (parts.length > 3 && !parts[3].isBlank()) {
                        for (String pair : parts[3].split(";")) {
                            String[] kv = pair.split(":");
                            s.setMark(kv[0], Double.parseDouble(kv[1]));
                        }
                    }
                    students.add(s);
                    count++;
                } catch (RuntimeException ex) {
                    System.out.println("Skipping invalid line: " + line);
                }
            }
        }
        return count;
    }

    /** Removes characters that would break the CSV format. */
    private static String clean(String text) {
        return text.replace(",", " ").replace(";", " ").replace(":", " ");
    }
}

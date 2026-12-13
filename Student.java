import java.util.LinkedHashMap;
import java.util.Map;

/**
 * A student with marks in several subjects.
 * Demonstrates: inheritance (extends Person), interface implementation,
 * method overriding, encapsulation, Comparable.
 */
public class Student extends Person implements Reportable, Comparable<Student> {
    private String course;
    private final Map<String, Double> marks = new LinkedHashMap<>();

    public Student(int id, String name, String course) {
        super(id, name);
        setCourse(course);
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        if (course == null || course.isBlank()) {
            throw new IllegalArgumentException("Course cannot be empty");
        }
        this.course = course.trim();
    }

    public void setMark(String subject, double mark) {
        if (mark < 0 || mark > 100) {
            throw new IllegalArgumentException("Marks must be between 0 and 100");
        }
        marks.put(subject.trim(), mark);
    }

    public Map<String, Double> getMarks() {
        return Map.copyOf(marks);
    }

    public double getAverage() {
        if (marks.isEmpty()) {
            return 0;
        }
        double total = 0;
        for (double m : marks.values()) {
            total += m;
        }
        return total / marks.size();
    }

    public char getGrade() {
        double avg = getAverage();
        if (avg >= 90) return 'A';
        if (avg >= 75) return 'B';
        if (avg >= 60) return 'C';
        if (avg >= 40) return 'D';
        return 'F';
    }

    @Override
    public String getRole() {
        return "Student";
    }

    @Override
    public String generateReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("----------------------------------------\n");
        sb.append(String.format("ID: %d | Name: %s | Course: %s%n", getId(), getName(), course));
        if (marks.isEmpty()) {
            sb.append("No marks recorded yet.\n");
        } else {
            for (Map.Entry<String, Double> e : marks.entrySet()) {
                sb.append(String.format("  %-15s %6.2f%n", e.getKey(), e.getValue()));
            }
            sb.append(String.format("Average: %.2f | Grade: %c%n", getAverage(), getGrade()));
        }
        sb.append("----------------------------------------");
        return sb.toString();
    }

    /** Natural order: higher average first. */
    @Override
    public int compareTo(Student other) {
        return Double.compare(other.getAverage(), this.getAverage());
    }
}

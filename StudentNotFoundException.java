/**
 * Thrown when a student ID does not exist.
 * Demonstrates: custom checked exceptions.
 */
public class StudentNotFoundException extends Exception {
    public StudentNotFoundException(int id) {
        super("No student found with ID " + id);
    }
}

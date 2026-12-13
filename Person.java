/**
 * Abstract base class for any person in the system.
 * Demonstrates: abstraction, encapsulation.
 */
public abstract class Person {
    private final int id;
    private String name;

    protected Person(int id, String name) {
        this.id = id;
        setName(name);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.name = name.trim();
    }

    /** Each subclass describes its own role (polymorphism). */
    public abstract String getRole();

    @Override
    public String toString() {
        return getRole() + " [ID=" + id + ", Name=" + name + "]";
    }
}

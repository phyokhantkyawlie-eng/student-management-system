package org.example;

public final class Student {
    private int id;
    private String name;
    private double gpa;

    public Student(int id, String name, double gpa) {
        setId(id);
        setName(name);
        setGpa(gpa);
    }

    public int getId() {
        return id;
    }

    // If the student is already indexed by ID, remove the old map entry
    // before changing the ID, then insert the student under the new key.
    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Student ID must be positive.");
        }
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Student name must not be blank.");
        }
        this.name = name.strip();
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        if (!Double.isFinite(gpa) || gpa < 0.0 || gpa > 4.0) {
            throw new IllegalArgumentException("GPA must be between 0.0 and 4.0.");
        }
        this.gpa = gpa;
    }

    @Override
    public String toString() {
        return "Student{id=" + id + ", name='" + name + "', gpa=" + gpa + "}";
    }

    @Override
    public boolean equals(Object other) {
        return other instanceof Student student && id == student.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}

package model;

// INHERITANCE: Professor extends Person
public class Professor extends Person {
    private String department;
    private double salary;

    public Professor(String id, String name, String email, String department, double salary) {
        super(id, name, email);
        this.department = department;
        this.salary = salary;
    }

    @Override
    public String getRole() {
        return "Professor";
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Dept: %s | Salary: $%.2f", department, salary);
    }
}

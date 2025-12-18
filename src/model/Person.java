package model;

// ABSTRACTION: Abstract class defining common attributes for people in the university
public abstract class Person {
    // ENCAPSULATION: Private fields accessed via protected/public methods
    private String id;
    private String name;
    private String email;

    public Person(String id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    // Abstract method forcing subclasses to define their specific role
    public abstract String getRole();

    // POLYMORPHISM: Overriding toString from Object class
    @Override
    public String toString() {
        return String.format("[%s] %s (%s) - %s", getRole(), name, id, email);
    }
}

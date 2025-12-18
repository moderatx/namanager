package model;

import java.util.ArrayList;
import java.util.List;

// INHERITANCE: Student extends Person
public class Student extends Person {
    private double gpa;
    private List<Course> enrolledCourses;

    public Student(String id, String name, String email, double gpa) {
        super(id, name, email);
        this.gpa = gpa;
        this.enrolledCourses = new ArrayList<>();
    }

    public void enroll(Course course) {
        enrolledCourses.add(course);
    }

    public List<Course> getEnrolledCourses() {
        return enrolledCourses;
    }

    @Override
    public String getRole() {
        return "Student";
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | GPA: %.2f | Courses: %d", gpa, enrolledCourses.size());
    }
}

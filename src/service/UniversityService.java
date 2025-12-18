package service;

import interfaces.IManagementService;
import model.Course;
import model.Person;
import model.Student;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

// POLYMORPHISM: Implementing the interface
public class UniversityService implements IManagementService {
    private List<Person> people;
    private List<Course> courses;

    public UniversityService() {
        this.people = new ArrayList<>();
        this.courses = new ArrayList<>();
    }

    @Override
    public void addPerson(Person person) {
        people.add(person);
        System.out.println("Added: " + person.getName() + " [" + person.getRole() + "]");
    }

    @Override
    public void createCourse(Course course) {
        courses.add(course);
        System.out.println("Created course: " + course.getTitle());
    }

    @Override
    public boolean enrollStudent(String studentId, String courseCode) {
        Optional<Person> studentOpt = people.stream()
            .filter(p -> p instanceof Student && p.getId().equals(studentId))
            .findFirst();

        Optional<Course> courseOpt = courses.stream()
            .filter(c -> c.getCode().equals(courseCode))
            .findFirst();

        if (studentOpt.isPresent() && courseOpt.isPresent()) {
            Student student = (Student) studentOpt.get();
            student.enroll(courseOpt.get());
            System.out.println("Enrolled " + student.getName() + " in " + courseOpt.get().getTitle());
            return true;
        }

        System.out.println("Enrollment failed: Student or Course not found.");
        return false;
    }

    @Override
    public List<Person> getAllPeople() {
        return people;
    }

    @Override
    public List<Course> getAllCourses() {
        return courses;
    }
}

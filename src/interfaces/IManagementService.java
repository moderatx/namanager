package interfaces;

import model.Course;
import model.Person;
import model.Student;
import java.util.List;

// ABSTRACTION: Interface defining the contract for management operations
public interface IManagementService {
    void addPerson(Person person);
    void createCourse(Course course);
    boolean enrollStudent(String studentId, String courseCode);
    List<Person> getAllPeople();
    List<Course> getAllCourses();
}

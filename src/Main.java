import interfaces.IManagementService;

import model.Course;
import model.Professor;
import model.Student;
import service.UniversityService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        IManagementService university = new UniversityService();
        Scanner scanner = new Scanner(System.in);

        // Seed data
        university.createCourse(new Course("CS101", "Intro to CS", 4));
        university.createCourse(new Course("MATH202", "Calculus II", 3));
        university.addPerson(new Professor("P001", "Dr. Alan Turing", "alan@uni.edu", "Computer Science", 120000));
        university.addPerson(new Student("S001", "Jane Doe", "jane@uni.edu", 3.8));

        while (true) {
            System.out.println("\n--- University Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. Add Professor");
            System.out.println("3. Create Course");
            System.out.println("4. Enroll Student");
            System.out.println("5. List All People");
            System.out.println("6. List All Courses");
            System.out.println("0. Exit");
            System.out.print("Select option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("ID: "); String sId = scanner.nextLine();
                    System.out.print("Name: "); String sName = scanner.nextLine();
                    System.out.print("Email: "); String sEmail = scanner.nextLine();
                    System.out.print("GPA: "); double gpa = Double.parseDouble(scanner.nextLine());
                    university.addPerson(new Student(sId, sName, sEmail, gpa));
                    break;
                case "2":
                    System.out.print("ID: "); String pId = scanner.nextLine();
                    System.out.print("Name: "); String pName = scanner.nextLine();
                    System.out.print("Email: "); String pEmail = scanner.nextLine();
                    System.out.print("Dept: "); String dept = scanner.nextLine();
                    System.out.print("Salary: "); double salary = Double.parseDouble(scanner.nextLine());
                    university.addPerson(new Professor(pId, pName, pEmail, dept, salary));
                    break;
                case "3":
                    System.out.print("Code: "); String code = scanner.nextLine();
                    System.out.print("Title: "); String title = scanner.nextLine();
                    System.out.print("Credits: "); int credits = Integer.parseInt(scanner.nextLine());
                    university.createCourse(new Course(code, title, credits));
                    break;
                case "4":
                    System.out.print("Student ID: "); String enrollSid = scanner.nextLine();
                    System.out.print("Course Code: "); String enrollCode = scanner.nextLine();
                    university.enrollStudent(enrollSid, enrollCode);
                    break;
                case "5":
                    System.out.println("\n--- People ---");
                    university.getAllPeople().forEach(System.out::println);
                    break;
                case "6":
                    System.out.println("\n--- Courses ---");
                    university.getAllCourses().forEach(System.out::println);
                    break;
                case "0":
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}

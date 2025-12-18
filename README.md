## About this project

This is my university OOP assignment from  Advanced Programing at GISMA University.  
The main goal was to practice inheritanse, interfaces, and basic console I/O in Java.
I focused more on code clarity than fancy UI.

How to Run
1.  Ensure you have **Java JDK 8 or higher** installed (`java -version`).
2.  Navigate to the `src` directory:
    ```bash
    cd java-assignment/src
    ```
3.  Compile the source code:
    ```bash
    javac Main.java
    ```
4.  Run the application:
    ```bash
    java Main
    ```
## Design decisions

- I kept everything console based to keep focusing on OOP instead of GUI code.
- I used `ArrayList` instead of a database because persistense wasn't required here.
- I didn’t implement deletion of students/courses because of time,but the service layer is written so it would be easy to add later.## Features
- **Manage People**: Add Students and Professors inheriting from a base Person class.
- **Manage Courses**: Create courses with credit values.
- **Enrollment System**: Enroll students in courses.
- **Data Listing**: View all people and courses in the system.

- ## Limitations / Future improvements

- No datasave on disk, when you exit everything is gone
- There is no input validation for dup IDs.
- I’d like to add a simple file-based persistence or SQLite backend for the future.
- 
## OOP Principles Demonstrated
- **Encapsulation**: Used private fields for all entities.
- **Inheritance**: `Student` and `Professor` extend `Person`.
- **Abstraction**: `Person` is abstract; generic functionality is defined in `IManagementService`.
- **Polymorphism**: `UniversityService` implements generic methods differently; `toString()` is overridden.

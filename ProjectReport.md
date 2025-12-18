# Project Report: University Management System

## Overview
This application is a console-based University Management System designed to demonstrate core Object-Oriented Programming (OOP) principles in Java. It allows users to manage university entities like Students, Professors, and Courses.

## Architecture
The project follows a standard layered architecture:
- **Model Layer**: Plain Old Java Objects (POJOs) representing entities.
- **Service Layer**: Contains business logic (`UniversityService`).
- **Interface Layer**: Defines contracts (`IManagementService`).

## OOP Principles Implementation

### 1. Encapsulation
For example, in `Student.java` I made `gpa` private and only expose it via `getGpa()`. I originally had it public but changed it after feedback to follow encapsulation strictly.

### 2. Inheritance
The code minimizes redundancy through inheritance.
- **Base Class**: `Person` (Abstract) holds common fields (`name`, `email`).
- **Subclasses**: `Student` and `Professor` extend `Person` to inherit these common traits while adding their own specific fields (e.g., `gpa` for Student, `salary` for Professor).

### 3. Polymorphism
Polymorphism allows objects to be treated as instances of their parent class (`Person`) or interface (`IManagementService`).
- **Method Overriding**: Example: `toString()` is overridden in `Student` to display GPA, and in `Professor` to display Salary, while still being callable on a generic `Person` object.
- **Interface Implementation**: `UniversityService` implements `IManagementService`, allowing the system to depend on the abstraction (interface) rather than the concrete implementation.

### 4. Abstraction
- The `Person` class is abstract because a generic "Person" does not exist in the university context—only specific roles do. It forces subclasses to implement `getRole()`.
- The `IManagementService` interface abstracts the business logic operations (`addPerson`, `createCourse`), hiding the underlying `ArrayList` implementation details from the `Main` class.

## Reflection

Initially I put most logic directly in `Main`. After testing, I refactored it into `UniversityService` so that I could unit test some of the methods without dealing with console input. That refactor helped me understand why separating concerns actually matters in practice.

## Conclusion
This project successfully encapsulates the requirements of a robust OOP design, providing an extensible foundation for a management system.

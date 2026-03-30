# Student Management System (VITyarthi SMS)

A comprehensive console-based Student Management System built with Java, designed to streamline student information management, course enrollment, and attendance tracking for educational institutions.

## Overview

The Student Management System is a Java application that provides a centralized platform for managing student records, courses, and attendance. It eliminates manual record-keeping, reduces errors, and provides instant access to critical information through an intuitive console interface.

## Features

### Student Management
- **Add Students**: Register new students with complete validation
- **View Details**: Retrieve comprehensive student information
- **Update Records**: Modify student information as needed
- **Delete Students**: Remove student records from the system
- **Search**: Find students by name with partial matching
- **List All**: View all registered students
- **Enrollment**: Enroll students in available courses

### Course Management
- **Add Courses**: Create new courses with faculty assignment and capacity limits
- **View Details**: Access complete course information including enrollment count
- **List Courses**: View all courses or filter by availability
- **Capacity Tracking**: Automatic monitoring of course enrollment limits
- **Faculty Assignment**: Link courses to faculty members

### Attendance Management
- **Mark Attendance**: Record daily attendance for students in courses
- **View Records**: Access attendance history by student or course
- **Calculate Percentage**: Automatic attendance percentage computation
- **Compliance Check**: Verify if attendance meets minimum requirements
- **Add Remarks**: Include notes with attendance records
- **Daily Reports**: View today's attendance across all courses

### Reporting & Analytics
- **Student Statistics**: Total student count and enrollment data
- **Course Statistics**: Total courses and availability metrics
- **Attendance Reports**: Individual and course-wise attendance percentages
- **Real-time Dashboard**: Instant access to key metrics

## Technologies/Tools Used

- **Language**: Java 8+
- **Architecture**: Layered Architecture (Model-Service-DAO-UI)
- **Design Patterns**:
  - DAO (Data Access Object) Pattern
  - Service Layer Pattern
  - Model-View separation
- **Testing**: JUnit 5
- **Build Tool**: Maven/Gradle compatible structure
- **Version Control**: Git

## Project Structure

```
vityarthi-java/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── vityarthi/
│   │               └── sms/
│   │                   ├── model/           # Data models
│   │                   │   ├── Student.java
│   │                   │   ├── Course.java
│   │                   │   └── Attendance.java
│   │                   ├── dao/             # Data access layer
│   │                   │   ├── StudentDAO.java
│   │                   │   ├── CourseDAO.java
│   │                   │   └── AttendanceDAO.java
│   │                   ├── service/         # Business logic
│   │                   │   ├── StudentService.java
│   │                   │   ├── CourseService.java
│   │                   │   └── AttendanceService.java
│   │                   ├── ui/              # User interface
│   │                   │   └── ConsoleUI.java
│   │                   ├── util/            # Utilities
│   │                   │   ├── ValidationUtil.java
│   │                   │   └── DataSeeder.java
│   │                   └── Main.java        # Application entry point
│   └── test/
│       └── java/
│           └── com/
│               └── vityarthi/
│                   └── sms/
│                       └── StudentServiceTest.java
├── diagrams/                                # UML and architecture diagrams
├── docs/                                    # Documentation
├── statement.md                             # Problem statement
└── README.md                                # This file
```

## System Architecture

The system follows a **Layered Architecture** pattern:

1. **Presentation Layer (UI)**: ConsoleUI handles user interaction
2. **Service Layer**: Business logic and validation (StudentService, CourseService, AttendanceService)
3. **Data Access Layer (DAO)**: Data management and CRUD operations
4. **Model Layer**: Domain entities (Student, Course, Attendance)
5. **Utility Layer**: Helper classes for validation and data seeding

## Installation & Setup

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- Java IDE (IntelliJ IDEA, Eclipse, or VS Code)
- Git (for version control)

### Steps to Install and Run

1. **Clone the Repository**
   ```bash
   git clone <your-repository-url>
   cd vityarthi-java
   ```

2. **Compile the Project**
   ```bash
   javac -d bin -sourcepath src/main/java src/main/java/com/vityarthi/sms/Main.java
   ```

3. **Run the Application**
   ```bash
   java -cp bin com.vityarthi.sms.Main
   ```

### Alternative: Using an IDE

1. Open the project in your preferred IDE (IntelliJ IDEA recommended)
2. Ensure JDK is configured (File > Project Structure > Project SDK)
3. Navigate to `src/main/java/com/vityarthi/sms/Main.java`
4. Right-click and select "Run Main.main()"

## Usage Guide

### Main Menu Navigation
Upon launching the application, you'll see the main menu with four options:

```
========== MAIN MENU ==========
1. Student Management
2. Course Management
3. Attendance Management
4. Reports
5. Exit
================================
```

### Sample Workflow

#### 1. Adding a Student
```
1. Select "Student Management" from main menu
2. Choose "Add Student"
3. Enter details:
   - Student ID: VIT006
   - Name: John Doe
   - Email: john.doe@vit.edu
   - Phone: 9876543215
   - Department: CSE
   - Semester: 2
   - CGPA: 8.5
```

#### 2. Enrolling in a Course
```
1. View available courses (Course Management > View Available Courses)
2. Go to Student Management > Enroll in Course
3. Enter Student ID and Course Code
4. System validates capacity and confirms enrollment
```

#### 3. Marking Attendance
```
1. Select "Attendance Management"
2. Choose "Mark Attendance"
3. Enter Student ID and Course Code
4. Indicate Present/Absent
5. Add optional remarks
```

## Sample Data

The system comes pre-loaded with sample data:

### Students
- VIT001: Rahul Sharma (CSE, Sem 3, CGPA 8.5)
- VIT002: Priya Kumar (CSE, Sem 2, CGPA 9.1)
- VIT003: Amit Patel (ECE, Sem 4, CGPA 7.8)
- VIT004: Sneha Singh (CSE, Sem 1, CGPA 8.2)
- VIT005: Vikram Verma (MECH, Sem 3, CGPA 7.5)

### Courses
- CSE101: Programming Fundamentals (Dr. Sharma, Capacity: 60)
- CSE201: Data Structures (Dr. Kumar, Capacity: 50)
- CSE301: Database Management (Dr. Patel, Capacity: 55)
- CSE401: Operating Systems (Dr. Singh, Capacity: 45)
- MAT101: Calculus (Dr. Verma, Capacity: 70)
- PHY101: Physics (Dr. Reddy, Capacity: 60)

## Testing

### Running Unit Tests

The project includes JUnit test cases for core functionality:

```bash
# Using Maven
mvn test

# Using Gradle
gradle test
```

### Test Coverage
- Student registration with validation
- Invalid email and phone number handling
- Semester validation (1-8)
- CGPA validation (0.0-10.0)
- Course enrollment with capacity checking
- Student retrieval and search operations

## Validation Rules

### Student Validation
- **Email**: Must match pattern `user@domain.com`
- **Phone**: Must be 10 digits starting with 6-9
- **Student ID**: 6-10 alphanumeric characters
- **Semester**: Between 1 and 8
- **CGPA**: Between 0.0 and 10.0

### Course Validation
- **Course Code**: Format `ABC123` (3 letters + 3 digits)
- **Credits**: Between 1 and 6
- **Max Capacity**: Must be greater than 0

## Error Handling

The system provides meaningful error messages for:
- Invalid input formats
- Duplicate entries
- Missing records
- Course capacity exceeded
- Validation failures
- Null or empty values

## Key Concepts Demonstrated

### Object-Oriented Programming
- **Encapsulation**: Private fields with public getters/setters
- **Abstraction**: Service layer abstracts business logic
- **Modularity**: Separation of concerns across layers

### Design Patterns
- **DAO Pattern**: Separates data access logic
- **Service Layer Pattern**: Centralizes business logic
- **Dependency Injection**: Services receive dependencies via constructor

### Best Practices
- Input validation at service layer
- Exception handling with meaningful messages
- Code organization and package structure
- Naming conventions and code readability
- Separation of UI and business logic

## Future Enhancements

1. **Database Integration**: Replace in-memory storage with MySQL/PostgreSQL
2. **GUI Development**: Create JavaFX or Swing-based interface
3. **Authentication**: Add user login and role-based access control
4. **File Export**: Generate PDF reports and Excel exports
5. **Email Notifications**: Automated alerts for low attendance
6. **Grade Management**: Integrate exam and grade tracking
7. **RESTful API**: Expose services via REST endpoints
8. **Mobile App**: Develop Android/iOS companion app

## Functional Requirements Met

✓ Three major functional modules (Student, Course, Attendance)
✓ Clear input/output structure
✓ Logical user interaction workflow
✓ User management (Student CRUD)
✓ Data processing (Attendance calculation)
✓ Reporting and analytics
✓ CRUD operations for all entities

## Non-Functional Requirements Met

✓ **Performance**: Fast in-memory operations
✓ **Security**: Input validation prevents injection attacks
✓ **Usability**: Clear menu structure and prompts
✓ **Reliability**: Exception handling ensures stability
✓ **Maintainability**: Modular code structure
✓ **Error Handling**: Comprehensive exception management
- GitHub: [your-github-username]

---

**Note**: This is a console-based application designed for educational purposes. Data is stored in-memory and will be lost when the application terminates.

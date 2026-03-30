# Use Case Diagram - Student Management System

## Actors
1. **Administrator**: Manages students, courses, and generates reports
2. **Faculty**: Marks attendance, views student records, manages courses
3. **Academic Coordinator**: Manages enrollments and course allocation

## Use Cases

### Student Management
- **UC-01**: Add Student
- **UC-02**: View Student Details
- **UC-03**: Update Student Information
- **UC-04**: Delete Student
- **UC-05**: Search Student
- **UC-06**: List All Students

### Course Management
- **UC-07**: Add Course
- **UC-08**: View Course Details
- **UC-09**: Update Course
- **UC-10**: Delete Course
- **UC-11**: List All Courses
- **UC-12**: View Available Courses

### Enrollment Management
- **UC-13**: Enroll Student in Course
- **UC-14**: Drop Student from Course
- **UC-15**: View Enrolled Courses

### Attendance Management
- **UC-16**: Mark Attendance
- **UC-17**: View Student Attendance
- **UC-18**: View Course Attendance
- **UC-19**: Calculate Attendance Percentage
- **UC-20**: Check Attendance Compliance

### Reporting
- **UC-21**: Generate Student Report
- **UC-22**: Generate Course Report
- **UC-23**: Generate Attendance Report
- **UC-24**: View Dashboard Statistics

## Use Case Diagram (Text Representation)

```
                    Student Management System

    +------------------+
    |  Administrator   |
    +------------------+
            |
            |---- UC-01: Add Student
            |---- UC-02: View Student
            |---- UC-03: Update Student
            |---- UC-04: Delete Student
            |---- UC-05: Search Student
            |---- UC-06: List All Students
            |---- UC-07: Add Course
            |---- UC-08: View Course
            |---- UC-21: Generate Reports
            |
    +------------------+
    |     Faculty      |
    +------------------+
            |
            |---- UC-16: Mark Attendance
            |---- UC-17: View Student Attendance
            |---- UC-18: View Course Attendance
            |---- UC-19: Calculate Attendance %
            |---- UC-02: View Student
            |---- UC-08: View Course
            |
    +------------------+
    | Academic Coord.  |
    +------------------+
            |
            |---- UC-13: Enroll Student in Course
            |---- UC-14: Drop Student from Course
            |---- UC-15: View Enrolled Courses
            |---- UC-11: List All Courses
            |---- UC-12: View Available Courses
            |---- UC-23: Generate Attendance Report
```

## Detailed Use Case Descriptions

### UC-01: Add Student
**Actor**: Administrator
**Description**: Register a new student in the system
**Preconditions**: Valid student information available
**Main Flow**:
1. Administrator selects "Add Student"
2. System prompts for student details
3. Administrator enters: ID, Name, Email, Phone, Department, Semester, CGPA
4. System validates input
5. System creates student record
6. System confirms successful registration

**Alternative Flow**:
- 4a. If validation fails, system displays error and returns to step 2

### UC-16: Mark Attendance
**Actor**: Faculty
**Description**: Record attendance for a student in a course
**Preconditions**: Student and course exist in system
**Main Flow**:
1. Faculty selects "Mark Attendance"
2. System prompts for Student ID and Course Code
3. Faculty enters required information
4. Faculty marks Present/Absent
5. Faculty optionally adds remarks
6. System records attendance with timestamp
7. System confirms attendance marked

**Alternative Flow**:
- 3a. If student or course not found, system displays error

### UC-13: Enroll Student in Course
**Actor**: Academic Coordinator
**Description**: Enroll a student in an available course
**Preconditions**: Student exists, course has available capacity
**Main Flow**:
1. Coordinator selects "Enroll in Course"
2. System prompts for Student ID and Course Code
3. Coordinator enters information
4. System checks course capacity
5. System enrolls student
6. System updates enrollment count
7. System confirms enrollment

**Alternative Flow**:
- 4a. If course is full, system displays "Course capacity exceeded"
- 4b. If student already enrolled, system displays error

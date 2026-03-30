# Class Diagram - Student Management System

## Class Diagram (Text Representation)

```
+------------------+         +------------------+         +------------------+
|     Student      |         |      Course      |         |   Attendance     |
+------------------+         +------------------+         +------------------+
| - studentId      |         | - courseCode     |         | - studentId      |
| - name           |         | - courseName     |         | - courseCode     |
| - email          |         | - credits        |         | - date           |
| - phone          |         | - faculty        |         | - isPresent      |
| - department     |         | - maxCapacity    |         | - remarks        |
| - semester       |         | - enrolledCount  |         +------------------+
| - enrolledCourses|         +------------------+         | + getStudentId() |
| - cgpa           |         | + getCourseCode()|         | + getCourseCode()|
+------------------+         | + getCourseName()|         | + getDate()      |
| + getStudentId() |         | + hasCapacity()  |         | + isPresent()    |
| + getName()      |         | + increment...() |         | + getRemarks()   |
| + getEmail()     |         | + decrement...() |         | + setters...     |
| + getDepartment()|         | + setters...     |         +------------------+
| + enrollCourse() |         +------------------+
| + dropCourse()   |                  ^
| + setters...     |                  |
+------------------+                  | uses
         |                            |
         | 1  *                       |
         +----------------------------+


+------------------+         +------------------+         +------------------+
|   StudentDAO     |         |    CourseDAO     |         | AttendanceDAO    |
+------------------+         +------------------+         +------------------+
|- studentDatabase |         |- courseDatabase  |         |- attendanceRecs  |
+------------------+         +------------------+         +------------------+
| + addStudent()   |         | + addCourse()    |         | + addAttendance()|
| + getStudent()   |         | + getCourse()    |         | + getAttendance..|
| + updateStudent()|         | + updateCourse() |         | + calculate...() |
| + deleteStudent()|         | + deleteCourse() |         +------------------+
| + getAllStudents()|        | + getAllCourses()|                 ^
| + searchStudents()|        | + getAvailable...|                 |
+------------------+         +------------------+                 |
         ^                            ^                            |
         |                            |                            |
         | uses                       | uses                       | uses
         |                            |                            |
+------------------+         +------------------+         +------------------+
| StudentService   |         |  CourseService   |         |AttendanceService |
+------------------+         +------------------+         +------------------+
|- studentDAO      |         |- courseDAO       |         |- attendanceDAO   |
|- courseDAO       |         +------------------+         |- studentDAO      |
+------------------+         | + addCourse()    |         |- courseDAO       |
| + registerStudent|         | + getCourseDetails|        +------------------+
| + getStudent...  |         | + updateCourse() |         | + markAttendance|
| + updateStudent..|         | + deleteCourse() |         | + getAttendance.|
| + deleteStudent()|         | + getAllCourses()|         | + getAttendance%|
| + enrollStudent..|         | + getAvailable...|         | + isAttendance..|
| + dropStudent... |         +------------------+         +------------------+
| + searchStudents()|                 ^                            ^
+------------------+                  |                            |
         ^                            |                            |
         |                            |                            |
         |                            |                            |
         +----------------------------+----------------------------+
                                      |
                              +------------------+
                              |    ConsoleUI     |
                              +------------------+
                              |- studentService  |
                              |- courseService   |
                              |- attendanceServ. |
                              |- scanner         |
                              +------------------+
                              | + start()        |
                              | + displayMenu()  |
                              | + studentMenu()  |
                              | + courseMenu()   |
                              | + attendanceMenu()|
                              | + reportMenu()   |
                              +------------------+
                                      ^
                                      |
                                      |
                              +------------------+
                              |      Main        |
                              +------------------+
                              | + main(args)     |
                              +------------------+


+------------------+         +------------------+
| ValidationUtil   |         |   DataSeeder     |
+------------------+         +------------------+
| (static methods) |         | + seedData()     |
+------------------+         | - seedCourses()  |
| + isValidEmail() |         | - seedStudents() |
| + isValidPhone() |         +------------------+
| + isValidStudent.|
| + isValidCourse..|
| + isNullOrEmpty()|
+------------------+
```

## Class Relationships

### Composition and Aggregation
- **Student** contains List<Course> (Aggregation)
- **StudentDAO** manages Map<String, Student> (Composition)
- **CourseDAO** manages Map<String, Course> (Composition)
- **AttendanceDAO** manages List<Attendance> (Composition)

### Dependency
- **StudentService** depends on StudentDAO and CourseDAO
- **CourseService** depends on CourseDAO
- **AttendanceService** depends on AttendanceDAO, StudentDAO, and CourseDAO
- **ConsoleUI** depends on all Service classes
- All Services use ValidationUtil

### Association
- **Attendance** links Student and Course (Many-to-Many relationship)
- **Student** can enroll in multiple Courses
- **Course** can have multiple Students enrolled

## Key Design Patterns

1. **DAO Pattern**: Separates data access logic (StudentDAO, CourseDAO, AttendanceDAO)
2. **Service Layer Pattern**: Encapsulates business logic (Service classes)
3. **Facade Pattern**: ConsoleUI provides simplified interface to complex subsystems
4. **Utility Pattern**: ValidationUtil and DataSeeder provide helper functions

# Sequence Diagrams - Student Management System

## Sequence Diagram 1: Register Student

```
User          ConsoleUI       StudentService    ValidationUtil    StudentDAO
 |                |                 |                 |               |
 |--Select Add--->|                 |                 |               |
 |                |--prompt inputs->|                 |               |
 |<--enter data---|                 |                 |               |
 |                |                 |                 |               |
 |                |--registerStudent(student)-------->|               |
 |                |                 |                 |               |
 |                |                 |--isValidEmail()->|               |
 |                |                 |<--return bool---|               |
 |                |                 |                 |               |
 |                |                 |--isValidPhone()->|               |
 |                |                 |<--return bool---|               |
 |                |                 |                 |               |
 |                |                 |--validate semester & CGPA       |
 |                |                 |                 |               |
 |                |                 |--addStudent(student)----------->|
 |                |                 |                 |               |
 |                |                 |                 |     [store]   |
 |                |                 |<--return true-------------------|
 |                |<--return true---|                 |               |
 |                |                 |                 |               |
 |<--success msg--|                 |                 |               |
 |                |                 |                 |               |

Alternative Flow (Validation Error):
 |                |                 |                 |               |
 |                |                 |--isValidEmail()->|               |
 |                |                 |<--return false--|               |
 |                |<--throw Exception: "Invalid email format"         |
 |<--error msg----|                 |                 |               |
```

## Sequence Diagram 2: Enroll Student in Course

```
User       ConsoleUI    StudentService   StudentDAO   CourseDAO   Course
 |             |              |              |            |          |
 |--Select---->|              |              |            |          |
 |   Enroll    |              |              |            |          |
 |             |--prompt IDs->|              |            |          |
 |<--enter IDs-|              |              |            |          |
 |             |              |              |            |          |
 |             |--enrollStudentInCourse(studentId, courseCode)       |
 |             |              |              |            |          |
 |             |              |--getStudent(studentId)--->|          |
 |             |              |<--return Student----------|          |
 |             |              |              |            |          |
 |             |              |--getCourse(courseCode)--------------->|
 |             |              |<--return Course-----------------------|
 |             |              |              |            |          |
 |             |              |--hasCapacity()----------------------->|
 |             |              |<--return true------------------------|
 |             |              |              |            |          |
 |             |              |--student.enrollCourse(course)        |
 |             |              |              |            |          |
 |             |              |--course.incrementEnrollment()------->|
 |             |              |              |            |          |
 |             |              |--updateStudent(student)-->|          |
 |             |              |<--return true-------------|          |
 |             |              |              |            |          |
 |             |              |--updateCourse(course)--------------->|
 |             |              |<--return true------------------------|
 |             |              |              |            |          |
 |             |<--return true|              |            |          |
 |             |              |              |            |          |
 |<--success---|              |              |            |          |
 |    msg      |              |              |            |          |

Alternative Flow (Course Full):
 |             |              |              |            |          |
 |             |              |--hasCapacity()----------------------->|
 |             |              |<--return false-----------------------|
 |             |<--throw Exception: "Course is full"                 |
 |<--error msg-|              |              |            |          |
```

## Sequence Diagram 3: Mark Attendance

```
User       ConsoleUI   AttendanceService  StudentDAO  CourseDAO  AttendanceDAO
 |             |              |               |           |            |
 |--Select---->|              |               |           |            |
 | Mark Attend |              |               |           |            |
 |             |--prompt----->|               |           |            |
 |<--enter data|              |               |           |            |
 |             |              |               |           |            |
 |             |--markAttendance(studentId, courseCode, isPresent, remarks)
 |             |              |               |           |            |
 |             |              |--getStudent(studentId)--->|            |
 |             |              |<--return Student----------|            |
 |             |              |               |           |            |
 |             |              |--getCourse(courseCode)--------------->|
 |             |              |<--return Course-----------------------|
 |             |              |               |           |            |
 |             |              |--create Attendance object             |
 |             |              |   (with current date)                 |
 |             |              |               |           |            |
 |             |              |--addAttendance(attendance)----------->|
 |             |              |               |           |  [store]  |
 |             |              |<--return true-----------------------|
 |             |              |               |           |            |
 |             |<--return true|               |           |            |
 |             |              |               |           |            |
 |<--success---|              |               |           |            |
 |    msg      |              |               |           |            |
```

## Sequence Diagram 4: Calculate Attendance Percentage

```
User      ConsoleUI   AttendanceService   AttendanceDAO   StudentDAO  CourseDAO
 |            |              |                 |              |          |
 |--Select--->|              |                 |              |          |
 | Check %    |              |                 |              |          |
 |            |--prompt IDs->|                 |              |          |
 |<--enter----|              |                 |              |          |
 |   IDs      |              |                 |              |          |
 |            |              |                 |              |          |
 |            |--getAttendancePercentage(studentId, courseCode)         |
 |            |              |                 |              |          |
 |            |              |--getStudent(studentId)-------->|          |
 |            |              |<--return Student---------------|          |
 |            |              |                 |              |          |
 |            |              |--getCourse(courseCode)--------------------->|
 |            |              |<--return Course------------------------------|
 |            |              |                 |              |          |
 |            |              |--calculateAttendancePercentage(studentId, courseCode)
 |            |              |                 |              |          |
 |            |              |                 | [iterate attendance records]
 |            |              |                 | [count total & present]  |
 |            |              |                 | [calculate percentage]   |
 |            |              |                 |              |          |
 |            |              |<--return 85.5%--|              |          |
 |            |              |                 |              |          |
 |            |<--return 85.5%|                |              |          |
 |            |              |                 |              |          |
 |<--display--|              |                 |              |          |
 |  percentage|              |                 |              |          |
```

## Key Interactions

### Object Creation Flow
1. **Main** creates DAO objects (StudentDAO, CourseDAO, AttendanceDAO)
2. **Main** creates Service objects, injecting DAOs
3. **Main** creates ConsoleUI, injecting Services
4. **Main** calls ConsoleUI.start()

### Data Flow
1. User interacts with **ConsoleUI**
2. **ConsoleUI** calls appropriate **Service** method
3. **Service** validates input using **ValidationUtil**
4. **Service** calls **DAO** methods to access/modify data
5. **DAO** performs operations on in-memory data structures
6. Results propagate back through the layers to the user

### Error Handling Flow
1. Invalid input detected at **Service** layer
2. **Service** throws Exception with descriptive message
3. **ConsoleUI** catches Exception
4. **ConsoleUI** displays error message to user
5. User can retry operation

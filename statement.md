# Student Management System - Problem Statement

## Project Title
**Student Management System (VITyarthi SMS)**

## Problem Statement

Educational institutions face significant challenges in managing student information, course enrollments, and attendance tracking manually. The lack of a centralized system leads to:

- **Data Inconsistency**: Multiple records of the same student scattered across different registers
- **Time Consumption**: Manual attendance marking and record-keeping is time-intensive
- **Error-Prone Processes**: Human errors in data entry and calculation of attendance percentages
- **Lack of Real-time Access**: Difficulty in quickly retrieving student information or generating reports
- **Course Management Issues**: Manual tracking of course capacity and student enrollments
- **Inefficient Communication**: Delayed information sharing between administration, faculty, and students

### Real-World Context
In many colleges and universities, administrative staff spend hours managing student records using spreadsheets or paper-based systems. Faculty members manually maintain attendance registers, and calculating attendance percentages becomes a tedious task at the end of each semester. Students often struggle to track their enrollment status and attendance records.

## Scope of the Project

### In Scope
1. **Student Information Management**: CRUD operations for student records including personal and academic details
2. **Course Management**: Adding, updating, and viewing course information with capacity management
3. **Enrollment System**: Students can enroll in courses with automatic capacity checking
4. **Attendance Tracking**: Mark and track attendance with automatic percentage calculation
5. **Search and Filter**: Search students by name or filter by department
6. **Basic Reporting**: View statistics like total students, courses, and attendance percentages

### Out of Scope
1. Payment and fee management
2. Examination and grade management system
3. Library management integration
4. Hostel or accommodation management
5. Online portal for students (web interface)
6. Email/SMS notification system
7. Advanced analytics and predictive features
8. Multi-user authentication and authorization
9. Database persistence (uses in-memory storage)

## Target Users

### Primary Users
1. **Administrative Staff**: Personnel responsible for maintaining student records and generating reports
2. **Faculty Members**: Instructors who need to mark attendance and manage course enrollments
3. **Academic Coordinators**: Staff managing course offerings and student enrollments

### User Needs
- **Administrators** need a fast way to add, update, and search student information
- **Faculty** need a simple interface to mark attendance and view student lists
- **Coordinators** need to manage courses and monitor enrollment capacity
- All users need quick access to reports and statistics

## High-Level Features

### 1. Student Management Module
- Add new students with validation (email, phone, CGPA, semester)
- View detailed student information
- Update student records
- Delete student records
- Search students by name
- List all students
- Filter students by department

### 2. Course Management Module
- Add new courses with faculty assignment
- View course details including enrollment count
- List all courses
- View available courses (with remaining capacity)
- Track course capacity and prevent over-enrollment
- Update course information

### 3. Attendance Management Module
- Mark daily attendance for students in courses
- View attendance records by student
- View attendance records by course
- Calculate attendance percentage automatically
- Check if attendance meets minimum requirements (e.g., 75%)
- View today's attendance
- Add remarks to attendance records

### 4. Enrollment System
- Enroll students in courses
- Drop students from courses
- Automatic capacity checking
- Update enrollment counts
- View student's enrolled courses

### 5. Reporting & Analytics
- Total student count
- Total course count
- Available course count
- Individual student attendance percentage
- Course-wise attendance statistics

## Expected Outcomes

Upon successful implementation, the system will:
1. Reduce manual effort in student data management by 70%
2. Eliminate data entry errors through validation
3. Provide instant access to student and course information
4. Automate attendance percentage calculation
5. Prevent course over-enrollment through capacity management
6. Enable quick decision-making with real-time statistics
7. Demonstrate practical application of Object-Oriented Programming concepts
8. Showcase proper software design patterns and clean architecture

## Technical Constraints

- Console-based user interface (no GUI)
- In-memory data storage (no database)
- Single-user system (no concurrent access handling)
- Java-based implementation
- No network/distributed features

## Success Criteria

The project will be considered successful if it:
1. Implements all three major functional modules (Student, Course, Attendance)
2. Provides complete CRUD operations for students and courses
3. Accurately calculates attendance percentages
4. Validates all user inputs
5. Handles errors gracefully with meaningful messages
6. Follows object-oriented design principles
7. Includes proper documentation and code comments
8. Demonstrates modular and maintainable code structure

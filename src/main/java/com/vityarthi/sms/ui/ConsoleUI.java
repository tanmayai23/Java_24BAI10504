package com.vityarthi.sms.ui;

import com.vityarthi.sms.model.*;
import com.vityarthi.sms.service.*;
import java.util.List;
import java.util.Scanner;

public class ConsoleUI {
    private StudentService studentService;
    private CourseService courseService;
    private AttendanceService attendanceService;
    private Scanner scanner;

    public ConsoleUI(StudentService studentService, CourseService courseService,
                    AttendanceService attendanceService) {
        this.studentService = studentService;
        this.courseService = courseService;
        this.attendanceService = attendanceService;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println("==============================================");
        System.out.println("   STUDENT MANAGEMENT SYSTEM - VITyarthi");
        System.out.println("==============================================");

        while (true) {
            displayMainMenu();
            int choice = getIntInput("Enter your choice: ");

            try {
                switch (choice) {
                    case 1:
                        studentMenu();
                        break;
                    case 2:
                        courseMenu();
                        break;
                    case 3:
                        attendanceMenu();
                        break;
                    case 4:
                        reportMenu();
                        break;
                    case 5:
                        System.out.println("\nThank you for using Student Management System!");
                        return;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void displayMainMenu() {
        System.out.println("\n========== MAIN MENU ==========");
        System.out.println("1. Student Management");
        System.out.println("2. Course Management");
        System.out.println("3. Attendance Management");
        System.out.println("4. Reports");
        System.out.println("5. Exit");
        System.out.println("================================");
    }

    private void studentMenu() throws Exception {
        System.out.println("\n--- Student Management ---");
        System.out.println("1. Add Student");
        System.out.println("2. View Student");
        System.out.println("3. Update Student");
        System.out.println("4. Delete Student");
        System.out.println("5. List All Students");
        System.out.println("6. Search Student");
        System.out.println("7. Enroll in Course");
        System.out.println("8. Back to Main Menu");

        int choice = getIntInput("Enter choice: ");

        switch (choice) {
            case 1:
                addStudent();
                break;
            case 2:
                viewStudent();
                break;
            case 3:
                updateStudent();
                break;
            case 4:
                deleteStudent();
                break;
            case 5:
                listAllStudents();
                break;
            case 6:
                searchStudent();
                break;
            case 7:
                enrollStudentInCourse();
                break;
            case 8:
                return;
            default:
                System.out.println("Invalid choice.");
        }
    }

    private void courseMenu() throws Exception {
        System.out.println("\n--- Course Management ---");
        System.out.println("1. Add Course");
        System.out.println("2. View Course");
        System.out.println("3. List All Courses");
        System.out.println("4. View Available Courses");
        System.out.println("5. Back to Main Menu");

        int choice = getIntInput("Enter choice: ");

        switch (choice) {
            case 1:
                addCourse();
                break;
            case 2:
                viewCourse();
                break;
            case 3:
                listAllCourses();
                break;
            case 4:
                listAvailableCourses();
                break;
            case 5:
                return;
            default:
                System.out.println("Invalid choice.");
        }
    }

    private void attendanceMenu() throws Exception {
        System.out.println("\n--- Attendance Management ---");
        System.out.println("1. Mark Attendance");
        System.out.println("2. View Student Attendance");
        System.out.println("3. View Course Attendance");
        System.out.println("4. Check Attendance Percentage");
        System.out.println("5. Back to Main Menu");

        int choice = getIntInput("Enter choice: ");

        switch (choice) {
            case 1:
                markAttendance();
                break;
            case 2:
                viewStudentAttendance();
                break;
            case 3:
                viewCourseAttendance();
                break;
            case 4:
                checkAttendancePercentage();
                break;
            case 5:
                return;
            default:
                System.out.println("Invalid choice.");
        }
    }

    private void reportMenu() {
        System.out.println("\n--- Reports ---");
        System.out.println("1. Total Students: " + studentService.getAllStudents().size());
        System.out.println("2. Total Courses: " + courseService.getAllCourses().size());
        System.out.println("3. Available Courses: " +
                courseService.getAvailableCourses().size());
        System.out.println("\nPress Enter to continue...");
        scanner.nextLine();
    }

    private void addStudent() throws Exception {
        System.out.println("\n=== Add New Student ===");
        String id = getStringInput("Student ID: ");
        String name = getStringInput("Name: ");
        String email = getStringInput("Email: ");
        String phone = getStringInput("Phone: ");
        String dept = getStringInput("Department: ");
        int sem = getIntInput("Semester: ");
        double cgpa = getDoubleInput("CGPA: ");

        Student student = new Student(id, name, email, phone, dept, sem, cgpa);
        studentService.registerStudent(student);
        System.out.println("Student added successfully!");
    }

    private void viewStudent() throws Exception {
        String id = getStringInput("Enter Student ID: ");
        Student student = studentService.getStudentDetails(id);
        System.out.println("\n" + student);
        System.out.println("Enrolled Courses: " + student.getEnrolledCourses().size());
    }

    private void updateStudent() throws Exception {
        String id = getStringInput("Enter Student ID: ");
        Student student = studentService.getStudentDetails(id);

        System.out.println("Updating: " + student.getName());
        String email = getStringInput("New Email (or press Enter to skip): ");
        if (!email.isEmpty()) student.setEmail(email);

        studentService.updateStudentInfo(student);
        System.out.println("Student updated successfully!");
    }

    private void deleteStudent() throws Exception {
        String id = getStringInput("Enter Student ID: ");
        studentService.deleteStudent(id);
        System.out.println("Student deleted successfully!");
    }

    private void listAllStudents() {
        List<Student> students = studentService.getAllStudents();
        System.out.println("\n=== All Students ===");
        for (Student s : students) {
            System.out.println(s);
        }
    }

    private void searchStudent() {
        String name = getStringInput("Enter name to search: ");
        List<Student> students = studentService.searchStudents(name);
        System.out.println("\n=== Search Results ===");
        for (Student s : students) {
            System.out.println(s);
        }
    }

    private void enrollStudentInCourse() throws Exception {
        String studentId = getStringInput("Student ID: ");
        String courseCode = getStringInput("Course Code: ");
        studentService.enrollStudentInCourse(studentId, courseCode);
        System.out.println("Student enrolled successfully!");
    }

    private void addCourse() throws Exception {
        System.out.println("\n=== Add New Course ===");
        String code = getStringInput("Course Code: ");
        String name = getStringInput("Course Name: ");
        int credits = getIntInput("Credits: ");
        String faculty = getStringInput("Faculty: ");
        int capacity = getIntInput("Max Capacity: ");

        Course course = new Course(code, name, credits, faculty, capacity);
        courseService.addCourse(course);
        System.out.println("Course added successfully!");
    }

    private void viewCourse() throws Exception {
        String code = getStringInput("Enter Course Code: ");
        Course course = courseService.getCourseDetails(code);
        System.out.println("\n" + course);
    }

    private void listAllCourses() {
        List<Course> courses = courseService.getAllCourses();
        System.out.println("\n=== All Courses ===");
        for (Course c : courses) {
            System.out.println(c);
        }
    }

    private void listAvailableCourses() {
        List<Course> courses = courseService.getAvailableCourses();
        System.out.println("\n=== Available Courses ===");
        for (Course c : courses) {
            System.out.println(c);
        }
    }

    private void markAttendance() throws Exception {
        String studentId = getStringInput("Student ID: ");
        String courseCode = getStringInput("Course Code: ");
        String present = getStringInput("Present? (yes/no): ");
        boolean isPresent = present.equalsIgnoreCase("yes");
        String remarks = getStringInput("Remarks (optional): ");

        attendanceService.markAttendance(studentId, courseCode, isPresent, remarks);
        System.out.println("Attendance marked successfully!");
    }

    private void viewStudentAttendance() throws Exception {
        String studentId = getStringInput("Student ID: ");
        List<Attendance> records = attendanceService.getStudentAttendance(studentId);
        System.out.println("\n=== Attendance Records ===");
        for (Attendance a : records) {
            System.out.println(a);
        }
    }

    private void viewCourseAttendance() throws Exception {
        String courseCode = getStringInput("Course Code: ");
        List<Attendance> records = attendanceService.getCourseAttendance(courseCode);
        System.out.println("\n=== Course Attendance ===");
        for (Attendance a : records) {
            System.out.println(a);
        }
    }

    private void checkAttendancePercentage() throws Exception {
        String studentId = getStringInput("Student ID: ");
        String courseCode = getStringInput("Course Code: ");
        double percentage = attendanceService.getAttendancePercentage(studentId, courseCode);
        System.out.printf("\nAttendance Percentage: %.2f%%\n", percentage);
    }

    private String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    private double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double value = Double.parseDouble(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }
}

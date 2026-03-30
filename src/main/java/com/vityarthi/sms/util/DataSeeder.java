package com.vityarthi.sms.util;

import com.vityarthi.sms.dao.*;
import com.vityarthi.sms.model.*;

public class DataSeeder {

    public static void seedData(StudentDAO studentDAO, CourseDAO courseDAO,
                               AttendanceDAO attendanceDAO) {
        seedCourses(courseDAO);
        seedStudents(studentDAO);
    }

    private static void seedCourses(CourseDAO courseDAO) {
        courseDAO.addCourse(new Course("CSE101", "Programming Fundamentals", 4,
                "Dr. Sharma", 60));
        courseDAO.addCourse(new Course("CSE201", "Data Structures", 4,
                "Dr. Kumar", 50));
        courseDAO.addCourse(new Course("CSE301", "Database Management", 3,
                "Dr. Patel", 55));
        courseDAO.addCourse(new Course("CSE401", "Operating Systems", 4,
                "Dr. Singh", 45));
        courseDAO.addCourse(new Course("MAT101", "Calculus", 4,
                "Dr. Verma", 70));
        courseDAO.addCourse(new Course("PHY101", "Physics", 3,
                "Dr. Reddy", 60));
    }

    private static void seedStudents(StudentDAO studentDAO) {
        studentDAO.addStudent(new Student("VIT001", "Rahul Sharma",
                "rahul.sharma@vit.edu", "9876543210", "CSE", 3, 8.5));
        studentDAO.addStudent(new Student("VIT002", "Priya Kumar",
                "priya.kumar@vit.edu", "9876543211", "CSE", 2, 9.1));
        studentDAO.addStudent(new Student("VIT003", "Amit Patel",
                "amit.patel@vit.edu", "9876543212", "ECE", 4, 7.8));
        studentDAO.addStudent(new Student("VIT004", "Sneha Singh",
                "sneha.singh@vit.edu", "9876543213", "CSE", 1, 8.2));
        studentDAO.addStudent(new Student("VIT005", "Vikram Verma",
                "vikram.verma@vit.edu", "9876543214", "MECH", 3, 7.5));
    }
}

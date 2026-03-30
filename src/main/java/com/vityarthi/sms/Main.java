package com.vityarthi.sms;

import com.vityarthi.sms.dao.*;
import com.vityarthi.sms.service.*;
import com.vityarthi.sms.ui.ConsoleUI;
import com.vityarthi.sms.util.DataSeeder;

public class Main {
    public static void main(String[] args) {
        StudentDAO studentDAO = new StudentDAO();
        CourseDAO courseDAO = new CourseDAO();
        AttendanceDAO attendanceDAO = new AttendanceDAO();

        DataSeeder.seedData(studentDAO, courseDAO, attendanceDAO);

        StudentService studentService = new StudentService(studentDAO, courseDAO);
        CourseService courseService = new CourseService(courseDAO);
        AttendanceService attendanceService = new AttendanceService(
                attendanceDAO, studentDAO, courseDAO);

        ConsoleUI ui = new ConsoleUI(studentService, courseService, attendanceService);
        ui.start();
    }
}

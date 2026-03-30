package com.vityarthi.sms.service;

import com.vityarthi.sms.dao.AttendanceDAO;
import com.vityarthi.sms.dao.StudentDAO;
import com.vityarthi.sms.dao.CourseDAO;
import com.vityarthi.sms.model.Attendance;
import java.time.LocalDate;
import java.util.List;

public class AttendanceService {
    private AttendanceDAO attendanceDAO;
    private StudentDAO studentDAO;
    private CourseDAO courseDAO;

    public AttendanceService(AttendanceDAO attendanceDAO, StudentDAO studentDAO,
                            CourseDAO courseDAO) {
        this.attendanceDAO = attendanceDAO;
        this.studentDAO = studentDAO;
        this.courseDAO = courseDAO;
    }

    public boolean markAttendance(String studentId, String courseCode,
                                  boolean isPresent, String remarks) throws Exception {
        if (studentDAO.getStudent(studentId) == null) {
            throw new Exception("Student not found with ID: " + studentId);
        }

        if (courseDAO.getCourse(courseCode) == null) {
            throw new Exception("Course not found with code: " + courseCode);
        }

        Attendance attendance = new Attendance(studentId, courseCode,
                LocalDate.now(), isPresent, remarks);

        return attendanceDAO.addAttendance(attendance);
    }

    public List<Attendance> getStudentAttendance(String studentId) throws Exception {
        if (studentDAO.getStudent(studentId) == null) {
            throw new Exception("Student not found with ID: " + studentId);
        }
        return attendanceDAO.getAttendanceByStudent(studentId);
    }

    public List<Attendance> getCourseAttendance(String courseCode) throws Exception {
        if (courseDAO.getCourse(courseCode) == null) {
            throw new Exception("Course not found with code: " + courseCode);
        }
        return attendanceDAO.getAttendanceByCourse(courseCode);
    }

    public double getAttendancePercentage(String studentId, String courseCode) throws Exception {
        if (studentDAO.getStudent(studentId) == null) {
            throw new Exception("Student not found");
        }

        if (courseDAO.getCourse(courseCode) == null) {
            throw new Exception("Course not found");
        }

        return attendanceDAO.calculateAttendancePercentage(studentId, courseCode);
    }

    public List<Attendance> getTodayAttendance() {
        return attendanceDAO.getAttendanceByDate(LocalDate.now());
    }

    public boolean isAttendanceSufficient(String studentId, String courseCode,
                                         double requiredPercentage) throws Exception {
        double percentage = getAttendancePercentage(studentId, courseCode);
        return percentage >= requiredPercentage;
    }
}

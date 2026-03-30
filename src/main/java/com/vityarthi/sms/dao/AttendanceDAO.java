package com.vityarthi.sms.dao;

import com.vityarthi.sms.model.Attendance;
import java.time.LocalDate;
import java.util.*;

public class AttendanceDAO {
    private List<Attendance> attendanceRecords;

    public AttendanceDAO() {
        this.attendanceRecords = new ArrayList<>();
    }

    public boolean addAttendance(Attendance attendance) {
        if (attendance == null) {
            return false;
        }
        attendanceRecords.add(attendance);
        return true;
    }

    public List<Attendance> getAttendanceByStudent(String studentId) {
        List<Attendance> result = new ArrayList<>();
        for (Attendance att : attendanceRecords) {
            if (att.getStudentId().equals(studentId)) {
                result.add(att);
            }
        }
        return result;
    }

    public List<Attendance> getAttendanceByCourse(String courseCode) {
        List<Attendance> result = new ArrayList<>();
        for (Attendance att : attendanceRecords) {
            if (att.getCourseCode().equals(courseCode)) {
                result.add(att);
            }
        }
        return result;
    }

    public List<Attendance> getAttendanceByDate(LocalDate date) {
        List<Attendance> result = new ArrayList<>();
        for (Attendance att : attendanceRecords) {
            if (att.getDate().equals(date)) {
                result.add(att);
            }
        }
        return result;
    }

    public double calculateAttendancePercentage(String studentId, String courseCode) {
        int totalClasses = 0;
        int attendedClasses = 0;

        for (Attendance att : attendanceRecords) {
            if (att.getStudentId().equals(studentId) &&
                att.getCourseCode().equals(courseCode)) {
                totalClasses++;
                if (att.isPresent()) {
                    attendedClasses++;
                }
            }
        }

        if (totalClasses == 0) {
            return 0.0;
        }
        return (attendedClasses * 100.0) / totalClasses;
    }

    public List<Attendance> getAllAttendance() {
        return new ArrayList<>(attendanceRecords);
    }
}

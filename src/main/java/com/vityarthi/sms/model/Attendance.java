package com.vityarthi.sms.model;

import java.io.Serializable;
import java.time.LocalDate;

public class Attendance implements Serializable {
    private static final long serialVersionUID = 1L;

    private String studentId;
    private String courseCode;
    private LocalDate date;
    private boolean isPresent;
    private String remarks;

    public Attendance() {}

    public Attendance(String studentId, String courseCode, LocalDate date,
                     boolean isPresent, String remarks) {
        this.studentId = studentId;
        this.courseCode = courseCode;
        this.date = date;
        this.isPresent = isPresent;
        this.remarks = remarks;
    }

    // Getters and Setters
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }

    public String getCourseCode() { return courseCode; }
    public void setCourseCode(String courseCode) { this.courseCode = courseCode; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public boolean isPresent() { return isPresent; }
    public void setPresent(boolean present) { isPresent = present; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }

    @Override
    public String toString() {
        return String.format("Attendance[Student=%s, Course=%s, Date=%s, Present=%b]",
                studentId, courseCode, date, isPresent);
    }
}

package com.vityarthi.sms.model;

import java.io.Serializable;

public class Course implements Serializable {
    private static final long serialVersionUID = 1L;

    private String courseCode;
    private String courseName;
    private int credits;
    private String faculty;
    private int maxCapacity;
    private int enrolledCount;

    public Course() {}

    public Course(String courseCode, String courseName, int credits,
                  String faculty, int maxCapacity) {
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.credits = credits;
        this.faculty = faculty;
        this.maxCapacity = maxCapacity;
        this.enrolledCount = 0;
    }

    // Getters and Setters
    public String getCourseCode() { return courseCode; }
    public void setCourseCode(String courseCode) { this.courseCode = courseCode; }

    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }

    public int getCredits() { return credits; }
    public void setCredits(int credits) { this.credits = credits; }

    public String getFaculty() { return faculty; }
    public void setFaculty(String faculty) { this.faculty = faculty; }

    public int getMaxCapacity() { return maxCapacity; }
    public void setMaxCapacity(int maxCapacity) { this.maxCapacity = maxCapacity; }

    public int getEnrolledCount() { return enrolledCount; }
    public void setEnrolledCount(int enrolledCount) { this.enrolledCount = enrolledCount; }

    public boolean hasCapacity() {
        return enrolledCount < maxCapacity;
    }

    public void incrementEnrollment() {
        if (hasCapacity()) {
            enrolledCount++;
        }
    }

    public void decrementEnrollment() {
        if (enrolledCount > 0) {
            enrolledCount--;
        }
    }

    @Override
    public String toString() {
        return String.format("Course[Code=%s, Name=%s, Credits=%d, Faculty=%s, Capacity=%d/%d]",
                courseCode, courseName, credits, faculty, enrolledCount, maxCapacity);
    }
}

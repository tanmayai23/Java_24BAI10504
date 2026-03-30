package com.vityarthi.sms.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Student implements Serializable {
    private static final long serialVersionUID = 1L;

    private String studentId;
    private String name;
    private String email;
    private String phone;
    private String department;
    private int semester;
    private List<Course> enrolledCourses;
    private double cgpa;

    public Student() {
        this.enrolledCourses = new ArrayList<>();
    }

    public Student(String studentId, String name, String email, String phone,
                   String department, int semester, double cgpa) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.department = department;
        this.semester = semester;
        this.cgpa = cgpa;
        this.enrolledCourses = new ArrayList<>();
    }

    // Getters and Setters
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public int getSemester() { return semester; }
    public void setSemester(int semester) { this.semester = semester; }

    public List<Course> getEnrolledCourses() { return enrolledCourses; }
    public void setEnrolledCourses(List<Course> courses) { this.enrolledCourses = courses; }

    public double getCgpa() { return cgpa; }
    public void setCgpa(double cgpa) { this.cgpa = cgpa; }

    public void enrollCourse(Course course) {
        if (!enrolledCourses.contains(course)) {
            enrolledCourses.add(course);
        }
    }

    public void dropCourse(String courseCode) {
        enrolledCourses.removeIf(c -> c.getCourseCode().equals(courseCode));
    }

    @Override
    public String toString() {
        return String.format("Student[ID=%s, Name=%s, Dept=%s, Sem=%d, CGPA=%.2f]",
                studentId, name, department, semester, cgpa);
    }
}

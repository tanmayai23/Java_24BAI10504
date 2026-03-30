package com.vityarthi.sms.service;

import com.vityarthi.sms.dao.StudentDAO;
import com.vityarthi.sms.dao.CourseDAO;
import com.vityarthi.sms.model.Student;
import com.vityarthi.sms.model.Course;
import com.vityarthi.sms.util.ValidationUtil;
import java.util.List;

public class StudentService {
    private StudentDAO studentDAO;
    private CourseDAO courseDAO;

    public StudentService(StudentDAO studentDAO, CourseDAO courseDAO) {
        this.studentDAO = studentDAO;
        this.courseDAO = courseDAO;
    }

    public boolean registerStudent(Student student) throws Exception {
        if (student == null) {
            throw new Exception("Student object cannot be null");
        }

        if (!ValidationUtil.isValidEmail(student.getEmail())) {
            throw new Exception("Invalid email format");
        }

        if (!ValidationUtil.isValidPhone(student.getPhone())) {
            throw new Exception("Invalid phone number format");
        }

        if (student.getSemester() < 1 || student.getSemester() > 8) {
            throw new Exception("Semester must be between 1 and 8");
        }

        if (student.getCgpa() < 0.0 || student.getCgpa() > 10.0) {
            throw new Exception("CGPA must be between 0.0 and 10.0");
        }

        boolean result = studentDAO.addStudent(student);
        if (!result) {
            throw new Exception("Student with ID " + student.getStudentId() + " already exists");
        }
        return true;
    }

    public Student getStudentDetails(String studentId) throws Exception {
        Student student = studentDAO.getStudent(studentId);
        if (student == null) {
            throw new Exception("Student not found with ID: " + studentId);
        }
        return student;
    }

    public boolean updateStudentInfo(Student student) throws Exception {
        if (student == null) {
            throw new Exception("Student object cannot be null");
        }

        if (!ValidationUtil.isValidEmail(student.getEmail())) {
            throw new Exception("Invalid email format");
        }

        boolean result = studentDAO.updateStudent(student);
        if (!result) {
            throw new Exception("Failed to update student. Student may not exist.");
        }
        return true;
    }

    public boolean deleteStudent(String studentId) throws Exception {
        boolean result = studentDAO.deleteStudent(studentId);
        if (!result) {
            throw new Exception("Student not found with ID: " + studentId);
        }
        return true;
    }

    public List<Student> searchStudents(String searchTerm) {
        return studentDAO.searchStudentsByName(searchTerm);
    }

    public List<Student> getAllStudents() {
        return studentDAO.getAllStudents();
    }

    public boolean enrollStudentInCourse(String studentId, String courseCode) throws Exception {
        Student student = studentDAO.getStudent(studentId);
        if (student == null) {
            throw new Exception("Student not found");
        }

        Course course = courseDAO.getCourse(courseCode);
        if (course == null) {
            throw new Exception("Course not found");
        }

        if (!course.hasCapacity()) {
            throw new Exception("Course is full. Maximum capacity reached.");
        }

        student.enrollCourse(course);
        course.incrementEnrollment();

        studentDAO.updateStudent(student);
        courseDAO.updateCourse(course);

        return true;
    }

    public boolean dropStudentFromCourse(String studentId, String courseCode) throws Exception {
        Student student = studentDAO.getStudent(studentId);
        if (student == null) {
            throw new Exception("Student not found");
        }

        Course course = courseDAO.getCourse(courseCode);
        if (course == null) {
            throw new Exception("Course not found");
        }

        student.dropCourse(courseCode);
        course.decrementEnrollment();

        studentDAO.updateStudent(student);
        courseDAO.updateCourse(course);

        return true;
    }
}

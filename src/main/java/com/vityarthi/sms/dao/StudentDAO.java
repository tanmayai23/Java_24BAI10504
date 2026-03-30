package com.vityarthi.sms.dao;

import com.vityarthi.sms.model.Student;
import java.util.*;

public class StudentDAO {
    private Map<String, Student> studentDatabase;

    public StudentDAO() {
        this.studentDatabase = new HashMap<>();
    }

    public boolean addStudent(Student student) {
        if (student == null || student.getStudentId() == null) {
            return false;
        }
        if (studentDatabase.containsKey(student.getStudentId())) {
            return false;
        }
        studentDatabase.put(student.getStudentId(), student);
        return true;
    }

    public Student getStudent(String studentId) {
        return studentDatabase.get(studentId);
    }

    public boolean updateStudent(Student student) {
        if (student == null || !studentDatabase.containsKey(student.getStudentId())) {
            return false;
        }
        studentDatabase.put(student.getStudentId(), student);
        return true;
    }

    public boolean deleteStudent(String studentId) {
        if (studentDatabase.containsKey(studentId)) {
            studentDatabase.remove(studentId);
            return true;
        }
        return false;
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(studentDatabase.values());
    }

    public List<Student> getStudentsByDepartment(String department) {
        List<Student> result = new ArrayList<>();
        for (Student student : studentDatabase.values()) {
            if (student.getDepartment().equalsIgnoreCase(department)) {
                result.add(student);
            }
        }
        return result;
    }

    public List<Student> searchStudentsByName(String name) {
        List<Student> result = new ArrayList<>();
        for (Student student : studentDatabase.values()) {
            if (student.getName().toLowerCase().contains(name.toLowerCase())) {
                result.add(student);
            }
        }
        return result;
    }

    public int getTotalStudentCount() {
        return studentDatabase.size();
    }
}

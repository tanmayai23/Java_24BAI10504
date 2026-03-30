package com.vityarthi.sms.dao;

import com.vityarthi.sms.model.Course;
import java.util.*;

public class CourseDAO {
    private Map<String, Course> courseDatabase;

    public CourseDAO() {
        this.courseDatabase = new HashMap<>();
    }

    public boolean addCourse(Course course) {
        if (course == null || course.getCourseCode() == null) {
            return false;
        }
        if (courseDatabase.containsKey(course.getCourseCode())) {
            return false;
        }
        courseDatabase.put(course.getCourseCode(), course);
        return true;
    }

    public Course getCourse(String courseCode) {
        return courseDatabase.get(courseCode);
    }

    public boolean updateCourse(Course course) {
        if (course == null || !courseDatabase.containsKey(course.getCourseCode())) {
            return false;
        }
        courseDatabase.put(course.getCourseCode(), course);
        return true;
    }

    public boolean deleteCourse(String courseCode) {
        if (courseDatabase.containsKey(courseCode)) {
            courseDatabase.remove(courseCode);
            return true;
        }
        return false;
    }

    public List<Course> getAllCourses() {
        return new ArrayList<>(courseDatabase.values());
    }

    public List<Course> getAvailableCourses() {
        List<Course> result = new ArrayList<>();
        for (Course course : courseDatabase.values()) {
            if (course.hasCapacity()) {
                result.add(course);
            }
        }
        return result;
    }

    public int getTotalCourseCount() {
        return courseDatabase.size();
    }
}

package com.vityarthi.sms.service;

import com.vityarthi.sms.dao.CourseDAO;
import com.vityarthi.sms.model.Course;
import java.util.List;

public class CourseService {
    private CourseDAO courseDAO;

    public CourseService(CourseDAO courseDAO) {
        this.courseDAO = courseDAO;
    }

    public boolean addCourse(Course course) throws Exception {
        if (course == null) {
            throw new Exception("Course object cannot be null");
        }

        if (course.getCredits() < 1 || course.getCredits() > 6) {
            throw new Exception("Credits must be between 1 and 6");
        }

        if (course.getMaxCapacity() <= 0) {
            throw new Exception("Maximum capacity must be greater than 0");
        }

        boolean result = courseDAO.addCourse(course);
        if (!result) {
            throw new Exception("Course with code " + course.getCourseCode() + " already exists");
        }
        return true;
    }

    public Course getCourseDetails(String courseCode) throws Exception {
        Course course = courseDAO.getCourse(courseCode);
        if (course == null) {
            throw new Exception("Course not found with code: " + courseCode);
        }
        return course;
    }

    public boolean updateCourse(Course course) throws Exception {
        if (course == null) {
            throw new Exception("Course object cannot be null");
        }

        boolean result = courseDAO.updateCourse(course);
        if (!result) {
            throw new Exception("Failed to update course. Course may not exist.");
        }
        return true;
    }

    public boolean deleteCourse(String courseCode) throws Exception {
        boolean result = courseDAO.deleteCourse(courseCode);
        if (!result) {
            throw new Exception("Course not found with code: " + courseCode);
        }
        return true;
    }

    public List<Course> getAllCourses() {
        return courseDAO.getAllCourses();
    }

    public List<Course> getAvailableCourses() {
        return courseDAO.getAvailableCourses();
    }

    public int getAvailableSeats(String courseCode) throws Exception {
        Course course = courseDAO.getCourse(courseCode);
        if (course == null) {
            throw new Exception("Course not found");
        }
        return course.getMaxCapacity() - course.getEnrolledCount();
    }
}

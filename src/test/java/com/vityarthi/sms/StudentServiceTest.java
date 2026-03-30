package com.vityarthi.sms;

import com.vityarthi.sms.dao.*;
import com.vityarthi.sms.model.*;
import com.vityarthi.sms.service.*;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class StudentServiceTest {
    private StudentService studentService;
    private StudentDAO studentDAO;
    private CourseDAO courseDAO;

    @BeforeEach
    public void setUp() {
        studentDAO = new StudentDAO();
        courseDAO = new CourseDAO();
        studentService = new StudentService(studentDAO, courseDAO);
    }

    @Test
    public void testRegisterStudent_ValidStudent_Success() throws Exception {
        Student student = new Student("VIT001", "John Doe", "john@vit.edu",
                "9876543210", "CSE", 3, 8.5);
        boolean result = studentService.registerStudent(student);
        assertTrue(result);
    }

    @Test
    public void testRegisterStudent_InvalidEmail_ThrowsException() {
        Student student = new Student("VIT002", "Jane Doe", "invalid-email",
                "9876543210", "CSE", 3, 8.5);
        assertThrows(Exception.class, () -> studentService.registerStudent(student));
    }

    @Test
    public void testRegisterStudent_InvalidSemester_ThrowsException() {
        Student student = new Student("VIT003", "Bob Smith", "bob@vit.edu",
                "9876543210", "CSE", 10, 8.5);
        assertThrows(Exception.class, () -> studentService.registerStudent(student));
    }

    @Test
    public void testGetStudentDetails_ExistingStudent_ReturnsStudent() throws Exception {
        Student student = new Student("VIT004", "Alice", "alice@vit.edu",
                "9876543210", "ECE", 2, 9.0);
        studentService.registerStudent(student);

        Student retrieved = studentService.getStudentDetails("VIT004");
        assertNotNull(retrieved);
        assertEquals("Alice", retrieved.getName());
    }

    @Test
    public void testGetStudentDetails_NonExistingStudent_ThrowsException() {
        assertThrows(Exception.class, () -> studentService.getStudentDetails("INVALID"));
    }

    @Test
    public void testEnrollStudentInCourse_Success() throws Exception {
        Student student = new Student("VIT005", "Charlie", "charlie@vit.edu",
                "9876543210", "CSE", 3, 8.0);
        studentService.registerStudent(student);

        Course course = new Course("CSE101", "Programming", 4, "Dr. Smith", 50);
        courseDAO.addCourse(course);

        boolean result = studentService.enrollStudentInCourse("VIT005", "CSE101");
        assertTrue(result);
    }
}

package com.sms;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.List;

public class StudentServiceTest {
    private StudentService service;

    @Before
    public void setUp() {
        service = new StudentService();
        service.addStudent(new Student(1, "Pralov", "pralov@cvr.ac.in", 88.5));
        service.addStudent(new Student(2, "Sirisha", "sirisha@cvr.ac.in", 91.0));
        service.addStudent(new Student(3, "Jagruthi", "jagruthi@cvr.ac.in", 75.0));
    }

    @Test
    public void testAddStudent() {
        service.addStudent(new Student(4, "Venkat", "venkat@cvr.ac.in", 60.0));
        assertEquals(4, service.getAllStudents().size());
    }

    @Test
    public void testGetStudentById_Found() {
        assertTrue(service.getStudentById(1).isPresent());
        assertEquals("Pralov", service.getStudentById(1).get().getName());
    }

    @Test
    public void testGetStudentById_NotFound() {
        assertFalse(service.getStudentById(99).isPresent());
    }

    @Test
    public void testGetAllStudents() {
        assertEquals(3, service.getAllStudents().size());
    }

    @Test
    public void testUpdateStudent_Success() {
        boolean result = service.updateStudent(1, "Pralov Updated", "pralov@cvr.ac.in", 95.0);
        assertTrue(result);
        assertEquals(95.0, service.getStudentById(1).get().getMarks(), 0.01);
    }

    @Test
    public void testUpdateStudent_NotFound() {
        boolean result = service.updateStudent(99, "X", "x@x.com", 50.0);
        assertFalse(result);
    }

    @Test
    public void testDeleteStudent_Success() {
        boolean result = service.deleteStudent(2);
        assertTrue(result);
        assertEquals(2, service.getAllStudents().size());
    }

    @Test
    public void testDeleteStudent_NotFound() {
        boolean result = service.deleteStudent(99);
        assertFalse(result);
    }

    @Test
    public void testGetAverageMarks() {
        double avg = service.getAverageMarks();
        assertEquals(84.83, avg, 0.1);
    }

    @Test
    public void testGetTopStudents() {
        List<Student> top = service.getTopStudents(85.0);
        assertEquals(2, top.size());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAddNullStudent() {
        service.addStudent(null);
    }
}

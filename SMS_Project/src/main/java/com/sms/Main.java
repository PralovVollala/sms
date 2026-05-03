package com.sms;

public class Main {
    public static void main(String[] args) {
        StudentService service = new StudentService();

        service.addStudent(new Student(1, "Pralov", "pralov@cvr.ac.in", 88.5));
        service.addStudent(new Student(2, "Sirisha", "sirisha@cvr.ac.in", 91.0));
        service.addStudent(new Student(3, "Jagruthi", "jagruthi@cvr.ac.in", 75.0));
        service.addStudent(new Student(4, "Venkat Sai", "venkat@cvr.ac.in", 62.0));

        System.out.println("=== Student Management System ===");
        System.out.println("\nAll Students:");
        service.getAllStudents().forEach(System.out::println);

        System.out.println("\nAverage Marks: " + service.getAverageMarks());

        System.out.println("\nTop Students (>=75):");
        service.getTopStudents(75).forEach(System.out::println);

        service.updateStudent(4, "Venkat Sai", "venkat@cvr.ac.in", 80.0);
        System.out.println("\nAfter Update - Student 4: " + service.getStudentById(4).orElse(null));

        service.deleteStudent(3);
        System.out.println("\nAfter Delete - Total Students: " + service.getAllStudents().size());
    }
}

package com.sms;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class StudentService {
    private List<Student> students = new ArrayList<>();

    public void addStudent(Student s) {
        if (s == null) throw new IllegalArgumentException("Student cannot be null");
        students.add(s);
    }

    public Optional<Student> getStudentById(int id) {
        return students.stream().filter(s -> s.getId() == id).findFirst();
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    public boolean updateStudent(int id, String name, String email, double marks) {
        Optional<Student> opt = getStudentById(id);
        if (opt.isPresent()) {
            opt.get().setName(name);
            opt.get().setEmail(email);
            opt.get().setMarks(marks);
            return true;
        }
        return false;
    }

    public boolean deleteStudent(int id) {
        return students.removeIf(s -> s.getId() == id);
    }

    public double getAverageMarks() {
        return students.stream().mapToDouble(Student::getMarks).average().orElse(0.0);
    }

    public List<Student> getTopStudents(double threshold) {
        List<Student> top = new ArrayList<>();
        for (Student s : students) {
            if (s.getMarks() >= threshold) top.add(s);
        }
        return top;
    }
}

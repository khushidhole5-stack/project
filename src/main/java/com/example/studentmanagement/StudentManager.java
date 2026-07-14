package com.example.studentmanagement;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class StudentManager {
    private final List<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    public Optional<Student> findById(int id) {
        return students.stream()
                .filter(student -> student.getId() == id)
                .findFirst();
    }

    public boolean removeById(int id) {
        return students.removeIf(student -> student.getId() == id);
    }

    public boolean updateStudent(int id, String name, int age, String grade) {
        Optional<Student> existing = findById(id);
        if (existing.isEmpty()) {
            return false;
        }
        Student student = existing.get();
        student.setName(name);
        student.setAge(age);
        student.setGrade(grade);
        return true;
    }
}

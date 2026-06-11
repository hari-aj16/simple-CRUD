package com.example.studentapi.service;

import com.example.studentapi.model.student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class studentService {

    private List<student> students = new ArrayList<>();

    // Add student
    public student addStudent(student student) {
        students.add(student);
        return student;
    }

    // Get all students
    public List<student> getAllStudents() {
        return students;
    }

    // Delete student by ID
    public String deleteStudent(int id) {
        students.removeIf(s -> s.getId() == id);
        return "Student deleted";
    }
}
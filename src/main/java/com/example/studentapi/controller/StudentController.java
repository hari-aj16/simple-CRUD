package com.example.studentapi.controller;

import com.example.studentapi.model.student;
import com.example.studentapi.service.studentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final studentService service;

    public StudentController(studentService service) {
        this.service = service;
    }

    // Add student
    @PostMapping
    public student addStudent(@RequestBody student student) {
        return service.addStudent(student);
    }

    // Get all students
    @GetMapping
    public List<student> getStudents() {
        return service.getAllStudents();
    }

    // Delete student
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {
        return service.deleteStudent(id);
    }
}
package com.klu.controller;


import org.springframework.web.bind.annotation.*;

import com.klu.entity.Student;
import com.klu.exception.InvalidInputException;
import com.klu.exception.StudentNotFoundException;

@RestController
@RequestMapping("/student")
public class StudentController {

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable String id) {

        int studentId;

        // Handle invalid input format
        try {
            studentId = Integer.parseInt(id);
        } catch (NumberFormatException e) {
            throw new InvalidInputException("Student ID must be a number");
        }

        // Dummy logic
        if (studentId != 1) {
            throw new StudentNotFoundException("Student with ID " + studentId + " not found");
        }

        return new Student(1, "John Doe");
    }
}
package com.example.swagger_check.controller;

import com.example.swagger_check.Dto.StudentRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class StudentController {

    @PostMapping("/addStudent")
    public String createStudent(@Valid @RequestBody StudentRequest request) {
        return "Student created: " + request.getName();
    }

    @GetMapping("/students")
    public String test() {
        return "Swagger demo is working!";
    }
}
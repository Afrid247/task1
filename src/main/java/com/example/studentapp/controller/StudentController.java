package com.example.studentapp.controller;


import com.example.studentapp.entity.Student;
import com.example.studentapp.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;

    @PostMapping("/create")
    public Student CreateStudent(@RequestBody Student student){
        return studentRepository.save(student);
    }

    @GetMapping("/get")
    public List<Student> getAllStudents(){
        return studentRepository.findAll();
    }
}

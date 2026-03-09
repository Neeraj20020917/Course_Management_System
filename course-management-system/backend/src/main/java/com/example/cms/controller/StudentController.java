package com.example.cms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.cms.entity.Student;
import com.example.cms.service.StudentService;
import java.util.List;

@RestController
@RequestMapping("/students")
@CrossOrigin("*")
public class StudentController {

    @Autowired
    private StudentService service;

    @GetMapping
    public List<Student> all(){
        return service.getAll();
    }

    @PostMapping
    public Student add(@RequestBody Student s){
        return service.save(s);
    }
}
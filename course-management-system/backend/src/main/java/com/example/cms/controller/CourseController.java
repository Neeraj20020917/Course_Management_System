package com.example.cms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.cms.entity.Course;
import com.example.cms.service.CourseService;
import java.util.List;

@RestController
@RequestMapping("/courses")
@CrossOrigin("*")
public class CourseController {

    @Autowired
    private CourseService service;

    @GetMapping
    public List<Course> all(){
        return service.getAll();
    }

    @PostMapping
    public Course add(@RequestBody Course c){
        return service.save(c);
    }
}
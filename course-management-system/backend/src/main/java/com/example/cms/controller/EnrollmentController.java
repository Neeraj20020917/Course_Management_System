package com.example.cms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.cms.entity.Enrollment;
import com.example.cms.service.EnrollmentService;
import java.util.List;

@RestController
@RequestMapping("/enrollments")
@CrossOrigin("*")
public class EnrollmentController {

    @Autowired
    private EnrollmentService service;

    @GetMapping
    public List<Enrollment> all(){
        return service.getAll();
    }

    @PostMapping
    public Enrollment add(@RequestBody Enrollment e){
        return service.save(e);
    }
}
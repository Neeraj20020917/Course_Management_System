package com.example.cms.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.cms.entity.Course;
import com.example.cms.repository.CourseRepo;
import java.util.List;

@Service
public class CourseService {
    @Autowired
    private CourseRepo repo;

    public List<Course> getAll(){
        return repo.findAll();
    }

    public Course save(Course c){
        return repo.save(c);
    }
}
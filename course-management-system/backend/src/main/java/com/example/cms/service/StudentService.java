package com.example.cms.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.cms.entity.Student;
import com.example.cms.repository.StudentRepo;
import java.util.List;

@Service
public class StudentService {
    @Autowired
    private StudentRepo repo;

    public List<Student> getAll(){
        return repo.findAll();
    }

    public Student save(Student s){
        return repo.save(s);
    }
}
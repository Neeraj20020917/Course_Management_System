package com.example.cms.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.cms.entity.Enrollment;
import com.example.cms.repository.EnrollmentRepo;
import java.util.List;

@Service
public class EnrollmentService {
    @Autowired
    private EnrollmentRepo repo;

    public List<Enrollment> getAll(){
        return repo.findAll();
    }

    public Enrollment save(Enrollment e){
        return repo.save(e);
    }
}
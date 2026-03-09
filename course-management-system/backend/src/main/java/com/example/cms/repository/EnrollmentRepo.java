package com.example.cms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.cms.entity.Enrollment;

public interface EnrollmentRepo extends JpaRepository<Enrollment, Long> {}
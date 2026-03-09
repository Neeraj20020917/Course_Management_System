package com.example.cms.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name="enrollments")
public class Enrollment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="student_id")
    private Long studentId;

    @Column(name="course_id")
    private Long courseId;
}
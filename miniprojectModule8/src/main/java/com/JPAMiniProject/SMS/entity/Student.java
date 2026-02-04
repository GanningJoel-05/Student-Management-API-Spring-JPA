package com.JPAMiniProject.SMS.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "student_id")
    private Long id;

    @Column(name = "student_name", nullable = false, length = 100)
    private String name;

    @Column(name = "student_email", nullable = false, length = 200)
    private String email;

    @Column(name = "student_course", nullable = false, length = 100)
    private String course;

    @Column(name = "student_marks", nullable = false, length = 5)
    private int marks;
}

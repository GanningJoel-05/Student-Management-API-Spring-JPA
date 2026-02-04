package com.JPAMiniProject.SMS.repository;

import com.JPAMiniProject.SMS.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // course based search
    List<Student> findByCourse(String course);

    // marks >= minMarks
    List<Student> findByMarksGreaterThanEqual(int marks);

    // sort by marks desc
    List<Student> findAllByOrderByMarksDesc();

    // top N students
    List<Student> findTop5ByOrderByMarksDesc(int n);

    // search by name (contains)
    List<Student> findByNameContainingIgnoreCase(String name);

    // update marks (JPQL)
    @Query("UPDATE Student s SET s.marks = :marks WHERE s.id = :id")
    @org.springframework.transaction.annotation.Transactional
    @org.springframework.data.jpa.repository.Modifying
    void updateStudentMarks(@Param("id") Long id, @Param("marks") int marks);
}

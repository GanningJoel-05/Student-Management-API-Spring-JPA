package com.JPAMiniProject.SMS.service;

import com.JPAMiniProject.SMS.entity.Student;
import com.JPAMiniProject.SMS.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public Student addStudent(Student student) {
        return repository.save(student);
    }

    public Student getStudent(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public Student updateStudent(Long id, Student updatedstudent) {
        Student existingStudent = getStudent(id);

        existingStudent.setName(updatedstudent.getName());
        existingStudent.setEmail(updatedstudent.getEmail());
        existingStudent.setCourse(updatedstudent.getCourse());
        existingStudent.setMarks(updatedstudent.getMarks());

        return repository.save(existingStudent);
    }

    public void deleteStudent(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Product not found with id: " + id);
        }
        repository.deleteById(id);
    }

    public List<Student> findStudentsByCourse(String course) {
        return repository.findByCourse(course);
    }

    public List<Student> findStudentsByMinMarks(int marks) {
        return repository.findByMarksGreaterThanEqual(marks);
    }

    public List<Student> getStudentsSortedByMarksDesc() {
        return repository.findAllByOrderByMarksDesc();
    }

    public List<Student> getTopNStudents(int n) {
        return repository.findTop5ByOrderByMarksDesc(n);
    }

    public void updateMarksOnly(Long id, int marks) {
        repository.updateStudentMarks(id, marks);
    }

    public List<Student> searchStudentsByName(String name) {
        return repository.findByNameContainingIgnoreCase(name);
    }
}

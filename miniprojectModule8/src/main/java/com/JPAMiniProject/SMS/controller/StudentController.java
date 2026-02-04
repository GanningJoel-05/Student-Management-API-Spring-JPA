package com.JPAMiniProject.SMS.controller;

import com.JPAMiniProject.SMS.entity.Student;
import com.JPAMiniProject.SMS.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @PostMapping
    public Student createStudent(@RequestBody Student student) {
        return service.addStudent(student);
    }

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable Long id) {
        return service.getStudent(id);
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return service.getAllStudents();
    }

    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id, @RequestBody Student student) {
        return service.updateStudent(id, student);
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {
        service.deleteStudent(id);
        return "Student Deleted Successfully!";
    }

    @GetMapping("/course/{course}")
    public List<Student> getStudentsByCourse(@PathVariable String course) {
        return service.findStudentsByCourse(course);
    }

    @GetMapping("/marks/{marks}")
    public List<Student> getStudentsByMinMarks(@PathVariable int marks) {
        return service.findStudentsByMinMarks(marks);
    }

    @GetMapping("/sort/marks")
    public List<Student> getStudentsSortedByMarks() {
        return service.getStudentsSortedByMarksDesc();
    }

    @GetMapping("/top/{n}")
    public List<Student> getTopNStudents(@PathVariable int n) {
        return service.getTopNStudents(n);
    }

    @PatchMapping("/{id}/marks/{marks}")
    public String updateMarks(@PathVariable Long id, @PathVariable int marks) {
        service.updateMarksOnly(id, marks);
        return "Student Marks Updated Successfully!";
    }

    @GetMapping("/search/{name}")
    public List<Student> searchStudents(@PathVariable String name) {
        return service.searchStudentsByName(name);
    }
}

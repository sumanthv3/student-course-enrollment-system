package com.micro.sumanth.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.micro.sumanth.entity.Student;
import com.micro.sumanth.service.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {

	 @Autowired
	    private StudentService studentService;

	    @PostMapping
	    public ResponseEntity<Student> createStudent(@RequestBody Student student) {
	        return ResponseEntity.ok(studentService.saveStudent(student));
	    }

	    @GetMapping
	    public ResponseEntity<List<Student>> getAllStudents() {
	        return ResponseEntity.ok(studentService.getAllStudents());
	    }

	    @GetMapping("/{id}")
	    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
	        return ResponseEntity.ok(studentService.getStudentById(id));
	    }

	    @PutMapping("/{id}")
	    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @RequestBody Student student) {
	        return ResponseEntity.ok(studentService.updateStudent(id, student));
	    }

	    @DeleteMapping("/{id}")
	    public ResponseEntity<String> deleteStudent(@PathVariable Long id) {
	        studentService.deleteStudentById(id);
	        return ResponseEntity.ok("Student deleted with ID: " + id);
	    }
}

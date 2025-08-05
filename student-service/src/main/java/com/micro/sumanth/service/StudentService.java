package com.micro.sumanth.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.micro.sumanth.entity.Student;
import com.micro.sumanth.repository.Studentrepo;

@Service
public class StudentService {
	
	 @Autowired
	    private Studentrepo studentRepository;

	    public Student saveStudent(Student student) {
	        return studentRepository.save(student);
	    }

	    public List<Student> getAllStudents() {
	        return studentRepository.findAll();
	    }

	    public Student getStudentById(Long id) {
	        return studentRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
	    }

	    public void deleteStudentById(Long id) {
	        Student student = studentRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
	        studentRepository.delete(student);
	    }

	    public Student updateStudent(Long id, Student updatedStudent) {
	        Student existingStudent = studentRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));

	        existingStudent.setName(updatedStudent.getName());
	        existingStudent.setEmail(updatedStudent.getEmail());
	        // set other fields as required

	        return studentRepository.save(existingStudent);
	    }
}

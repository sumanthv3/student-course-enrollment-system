package com.micro.sumanth.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.micro.sumanth.client.CourseClient;
import com.micro.sumanth.client.StudentClient;
import com.micro.sumanth.dto.CourseDTO;
import com.micro.sumanth.dto.EnrollmentDetailsDTO;
import com.micro.sumanth.dto.StudentDTO;
import com.micro.sumanth.entity.Enrollment;
import com.micro.sumanth.repository.Enrollmentrepo;

@Service
public class EnrollmentService {

    @Autowired
    private Enrollmentrepo enrollmentRepository;

    @Autowired
    private StudentClient studentClient;

    @Autowired
    private CourseClient courseClient;

    // Create enrollment
    public Enrollment createEnrollment(Enrollment enrollment) {
        StudentDTO student = studentClient.getStudentById(enrollment.getStudentId());
        CourseDTO course = courseClient.getCourseById(enrollment.getCourseId());

        if (student == null || course == null) {
            throw new RuntimeException("Student or Course not found");
        }

        return enrollmentRepository.save(enrollment);
    }

    // Get all enrollments
    public List<Enrollment> getAllEnrollments() {
        return enrollmentRepository.findAll();
    }

    // Get single enrollment
    public Enrollment getEnrollmentById(Long id) {
        return enrollmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Enrollment not found"));
    }

    // Update enrollment
    public Enrollment updateEnrollment(Long id, Enrollment updated) {
        Enrollment existing = enrollmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Enrollment not found"));

        existing.setCourseId(updated.getCourseId());
        existing.setStudentId(updated.getStudentId());
        return enrollmentRepository.save(existing);
    }

    // Delete enrollment
    public void deleteEnrollment(Long id) {
        enrollmentRepository.deleteById(id);
    }

    // ✅ Get full details of enrollment with student & course info
    public EnrollmentDetailsDTO getDetails(Long id) {
        Enrollment enrollment = enrollmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Enrollment not found"));

        StudentDTO student = studentClient.getStudentById(enrollment.getStudentId());
        CourseDTO course = courseClient.getCourseById(enrollment.getCourseId());

        return new EnrollmentDetailsDTO(enrollment.getId(), student, course);
    }
}

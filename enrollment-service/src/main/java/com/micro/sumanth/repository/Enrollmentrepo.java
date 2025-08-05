package com.micro.sumanth.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.micro.sumanth.entity.Enrollment;

public interface Enrollmentrepo extends JpaRepository<Enrollment, Long>{
	 List<Enrollment> findByStudentId(Long studentId);
	 List<Enrollment> findByCourseId(Long courseId);
}

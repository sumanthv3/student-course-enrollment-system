package com.micro.sumanth.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.micro.sumanth.entity.Course;

public interface Courserepo extends JpaRepository<Course, Long>{

}

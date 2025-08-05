package com.micro.sumanth.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.micro.sumanth.entity.Student;

public interface Studentrepo extends JpaRepository<Student, Long>{

}

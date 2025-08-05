package com.micro.sumanth.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EnrollmentDetailsDTO {
	
	 private Long id;
	 private StudentDTO student;
	 private CourseDTO course;
}

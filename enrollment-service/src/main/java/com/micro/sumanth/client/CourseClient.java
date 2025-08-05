package com.micro.sumanth.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.micro.sumanth.dto.CourseDTO;

@FeignClient("course-service")
public interface CourseClient {
	@GetMapping("/courses/{id}")
    CourseDTO getCourseById(@PathVariable Long id);
}

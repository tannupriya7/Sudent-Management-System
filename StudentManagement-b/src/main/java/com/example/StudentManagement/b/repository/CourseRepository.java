package com.example.StudentManagement.b.repository;

import java.awt.print.Pageable;
import java.util.List;

import org.springframework.boot.data.autoconfigure.web.DataWebProperties.Sort;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.StudentManagement.b.model.Courses;

public interface CourseRepository extends JpaRepository<Courses, Long>{
	
boolean existsByCourseCodeIgnoreCase(String code);
	
	boolean existsByCourseCodeIgnoreCaseAndIdNot(String code, Long id);
	
	Page<Courses> findByActiveTrue(Pageable pageable);
	
	List<Courses> findByActiveTrue(Sort sort);
}



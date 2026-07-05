package com.example.StudentManagement.b.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.example.StudentManagement.b.dto.EnrollmentDTO;
import com.example.StudentManagement.b.dto.EnrollmentSummaryDTO;

public interface EnrollmentService {

    void enrollStudentToCourses(EnrollmentDTO enrollmentDTO);

    Page<EnrollmentSummaryDTO> getEnrolledStudents(int page, int size);

    EnrollmentSummaryDTO findEnrolledStudentCourseDetails(Long studentId);

    List<EnrollmentSummaryDTO> getRecentlyEnrolledStudents();
}
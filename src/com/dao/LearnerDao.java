package com.dao;

import com.dto.CourseDto;
import com.dto.CourseInstructorStatDto;
import com.dto.EnrolledCourseDto;
import com.dto.ProductDto;

import java.util.List;
import java.util.Map;

// interface - only method declarations
public interface LearnerDao {
    Map<String, List<CourseDto>> viewCoursesByInstructorV1();
    List<CourseInstructorStatDto> viewCoursesByInstructorV2();

    // my enrolled courses
    List<EnrolledCourseDto> getMyCourses(String username);

    // all products with category name
    List<ProductDto> getAllProducts();

    // enroll in a course
    double enroll(String username, int courseId, String coupon);

    // update profile
    boolean updateProfile(String username, String name, String phone, String email);
}

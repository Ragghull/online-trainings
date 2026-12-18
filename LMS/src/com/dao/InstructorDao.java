package com.dao;

import com.dto.CourseDto;

import java.util.List;

// interface - only method declarations
public interface InstructorDao {
    // courses of logged in instructor
    List<CourseDto> getMyCourses(String username);
}

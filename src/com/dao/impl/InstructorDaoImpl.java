package com.dao.impl;

import com.dao.InstructorDao;
import com.dto.CourseDto;
import com.repository.InstructorRepository;

import java.util.List;

// implements the dao interface
public class InstructorDaoImpl implements InstructorDao {
    InstructorRepository instructorRepository = new InstructorRepository();

    // instructor option 1 - view my allocated courses
    @Override
    public List<CourseDto> getMyCourses(String username) {
        return instructorRepository.getMyCourses(username);
    }
}

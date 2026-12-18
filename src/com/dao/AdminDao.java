package com.dao;

import com.dto.CourseDto;
import com.dto.InstructorDto;
import com.dto.LearnerDto;
import com.model.Instructor;

import java.util.List;

// interface - only method declarations
public interface AdminDao {
    List<CourseDto> getCourseInfo();

    List<LearnerDto> getLearnerInfo();

    List<CourseDto> getCourseInfoByDepartment();

    List<CourseDto> getCourseInfoWithSorting();

    // view instructors
    List<InstructorDto> getInstructorInfo();

    // onboard instructor
    boolean onboardInstructor(Instructor instructor);

    // delete learner
    boolean deleteLearner(int learnerId);

    List<CourseDto> getCourseSortedbyFee();
}
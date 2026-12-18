package com.dao.impl;

import com.dao.LearnerDao;
import com.dto.CourseDto;
import com.dto.CourseInstructorStatDto;
import com.dto.EnrolledCourseDto;
import com.dto.ProductDto;
import com.repository.AdminRepository;
import com.repository.LearnerRepository;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

// implements the dao interface
public class LearnerDaoImpl implements LearnerDao {
    AdminRepository adminRepository = new AdminRepository();
    LearnerRepository learnerRepository = new LearnerRepository();

    @Override
    public Map<String, List<CourseDto>> viewCoursesByInstructorV1() { // group by using streams
        List<CourseDto> listCourses = adminRepository.getCourseInfo();

        return listCourses.stream()
                .collect(Collectors.groupingBy(CourseDto::instructorName));
    }

    @Override
    public List<CourseInstructorStatDto> viewCoursesByInstructorV2() { // group by using SQL
        List<CourseInstructorStatDto> list =  adminRepository.getCourseInstructorStat();
        return list;
    }
    // do one group by using sql

    // learner option 1 - see my enrolled courses
    @Override
    public List<EnrolledCourseDto> getMyCourses(String username) {
        return learnerRepository.getMyCourses(username);
    }

    // learner option 6 - see all the products with their category name
    @Override
    public List<ProductDto> getAllProducts() {
        return learnerRepository.getAllProducts();
    }
    // call enroll proc
    // learner option 2 - enroll in a course
    @Override
    public double enroll(String username, int courseId, String coupon) {
        // checks are done inside the procedure
        return learnerRepository.enroll(username, courseId, coupon);
    }

    // learner option 5 - update my profile
    @Override
    public boolean updateProfile(String username, String name, String phone, String email) {
        // validation before updating db
        if (name.isBlank()) {
            IO.println("Name cannot be empty");
            return false;
        }
        if (phone.isBlank()) {
            IO.println("Phone cannot be empty");
            return false;
        }
        if (!email.contains("@")) {
            IO.println("Invalid email, it must contain @");
            return false;
        }
        return learnerRepository.updateProfile(username, name, phone, email);
    }
}

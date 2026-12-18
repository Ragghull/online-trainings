package com.dao.test;

import com.dao.LearnerDao;
import com.dao.impl.LearnerDaoImpl;
import com.dto.CourseDto;
import com.utility.CourseSortUtility;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// profile validation + sort tests (no db)
public class LearnerDaoValidationTest {
    LearnerDao learnerDao;
    CourseSortUtility courseSortUtility;

    @BeforeEach // before each test case
    public void init(){
        learnerDao = new LearnerDaoImpl();
        courseSortUtility = new CourseSortUtility();
    }

    // test methods are always void
    @Test
    public void updateProfileValidation(){
        // UC 1: blank name
        Assertions.assertFalse(learnerDao.updateProfile("harry", "", "9999999999", "harry@gmail.com"));
        // only spaces is also blank
        Assertions.assertFalse(learnerDao.updateProfile("harry", "   ", "9999999999", "harry@gmail.com"));

        // UC 2: blank phone
        Assertions.assertFalse(learnerDao.updateProfile("harry", "Harry Potter", "", "harry@gmail.com"));

        // UC 3: email without @
        Assertions.assertFalse(learnerDao.updateProfile("harry", "Harry Potter", "9999999999", "harrygmail.com"));

    }

    @Test
    public void compareCourseByFee(){
        CourseDto dto1 = new CourseDto(1,"course 1", 1000, "instructor 1", "department 1");
        CourseDto dto2 = new CourseDto(3,"course 2", 9000, "instructor 2", "department 2");
        CourseDto dto3 = new CourseDto(2,"course 3", 1000, "instructor 1", "department 1");

        // UC 1: first fee lower -> negative
        Assertions.assertTrue(courseSortUtility.compare(dto1, dto2) < 0);

        // UC 2: first fee higher -> positive
        Assertions.assertTrue(courseSortUtility.compare(dto2, dto1) > 0);

        // UC 3: same fee -> 0
        Assertions.assertEquals(0, courseSortUtility.compare(dto1, dto3));
    }

    @AfterEach // after each test case
    public void destroy(){
        // making null makes object eligible for garbage collector
        learnerDao = null;
        courseSortUtility = null;
    }
}

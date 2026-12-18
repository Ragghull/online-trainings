package com.controller;

import com.dao.LearnerDao;
import com.dao.impl.LearnerDaoImpl;
import com.dto.CourseDto;
import com.dto.CourseInstructorStatDto;
import com.dto.EnrolledCourseDto;
import com.dto.ProductDto;
import com.exception.EnrollmentException;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class LearnerController {
    Scanner sc = new Scanner(System.in);
    // interface ref, impl object (polymorphism)
    LearnerDao learnerDao = new LearnerDaoImpl();

    // username of logged in learner
    public void process(String username) {
        while(true){
            IO.println("--------------Learner Dashboard-----------");
            IO.println("1 to see all enrolled courses");
            IO.println("2 to enroll in a course");
            IO.println("3. View Courses by Instructor"); // done
            IO.println("4. View Courses & Instructor Stat"); //done
            IO.println("5 to update my profile");
            IO.println("6 to see all the products");
            IO.println("0 to logout");
            IO.println("------------------------------------------");
            int input = sc.nextInt();
            // remove leftover newline after nextInt
            sc.nextLine();
            if(input == 0) break;

            switch(input){
                // learner option 1 - see my enrolled courses
                case 1->{
                    List<EnrolledCourseDto> list = learnerDao.getMyCourses(username);
                    if (list.isEmpty()) {
                        IO.println("You have not enrolled in any course yet");
                    } else {
                        list.forEach(System.out :: println);
                    }
                }
                // learner option 2 - enroll in a course
                case 2->{
                    IO.println("Enter course id: ");
                    // nextLine + parseInt to avoid the nextInt newline problem
                    int courseId = Integer.parseInt(sc.nextLine().trim());
                    IO.println("Enter coupon code (NEW10 / LMS20 / NONE): ");
                    String coupon = sc.nextLine().trim().toUpperCase();
                    if (coupon.equals("NONE") || coupon.isEmpty()) {
                        coupon = null; // no coupon = null
                    }
                    try {
                        double amountPaid = learnerDao.enroll(username, courseId, coupon);
                        IO.println("Enrolled successfully! Amount paid: " + amountPaid);
                    } catch (EnrollmentException e) {
                        // error message from the procedure
                        IO.println("Enrollment failed: " + e.getMessage());
                    }
                }
                case 3->{
                    Map<String, List<CourseDto>> map = learnerDao.viewCoursesByInstructorV1();
                    for(String key :map.keySet()){ // key is instructor_name
                        IO.println("Instructor: " + key.toUpperCase());
                        List<CourseDto> list = map.get(key);
                        IO.println("--courses taught by instructor " + key);
                        list.forEach(System.out :: println);
                    }
                }
                case 4->{
                    List<CourseInstructorStatDto> listDto = learnerDao.viewCoursesByInstructorV2();
                    listDto.forEach(System.out :: println);
                }
                // learner option 5 - update my profile
                case 5->{
                    // nextLine because name can have spaces
                    IO.println("Enter new name: ");
                    String name = sc.nextLine().trim();
                    IO.println("Enter new phone: ");
                    String phone = sc.nextLine().trim();
                    IO.println("Enter new email: ");
                    String email = sc.nextLine().trim();
                    boolean isUpdated = learnerDao.updateProfile(username, name, phone, email);
                    if (isUpdated) {
                        IO.println("Profile updated");
                    } else {
                        IO.println("Profile not updated");
                    }
                }

                // learner option 6 - see all the products with their category name
                case 6->{
                    List<ProductDto> list = learnerDao.getAllProducts();
                    if (list.isEmpty()) {
                        IO.println("No products found");
                    } else {
                        list.forEach(System.out :: println);
                    }
                }
                default->{IO.println("Invalid input");}
            }
        }


    }
}

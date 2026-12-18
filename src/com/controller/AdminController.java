package com.controller;

import com.dao.AdminDao;
import com.dao.impl.AdminDaoImpl;
import com.dto.CourseDto;
import com.dto.InstructorDto;
import com.dto.LearnerDto;
import com.enums.Role;
import com.model.Contact;
import com.model.Instructor;
import com.model.User;

import java.util.List;
import java.util.Scanner;
import java.util.stream.Stream;

public class AdminController {

    Scanner sc = new Scanner(System.in);
    // interface ref, impl object (polymorphism)
    AdminDao adminDao = new AdminDaoImpl();

    public void displayMenu(){
        IO.println("----------ADMIN------------");
        IO.println("1 to onboard instructor"); // done
        IO.println("2 to view course info"); // done
        IO.println("3 to view learner info"); // done
        IO.println("4 to view instructor info"); // done
        IO.println("5 to view course info for specific department"); // done
        IO.println("6 to view course info with sorting options");
        IO.println("7 to delete a learner");
        IO.println("8 to view courses sorted by fee");
        IO.println("0 to Exit"); //done
        IO.println("---------------------------");
    }

    // admin option 1 - onboard instructor
    public void instructorSignUp() {
        // nextLine used to avoid the nextInt newline problem
        IO.println("Enter instructor name: ");
        String name = sc.nextLine().trim();
        IO.println("Enter username: ");
        String username = sc.nextLine().trim();
        IO.println("Enter password: ");
        String password = sc.nextLine().trim();
        IO.println("Enter primary contact: ");
        String phone = sc.nextLine().trim();
        IO.println("Enter main email: ");
        String email = sc.nextLine().trim();
        IO.println("Enter salary: ");
        double salary = Double.parseDouble(sc.nextLine().trim());

        // create objects and send to dao
        User user = new User(username, password, Role.INSTRUCTOR, true);
        Contact contact = new Contact();
        contact.setPrimaryContact(phone);
        contact.setPrimaryEmail(email);

        Instructor instructor = new Instructor();
        instructor.setName(name);
        instructor.setSalary(salary);
        instructor.setUser(user);
        instructor.setContact(contact);

        boolean isSaved = adminDao.onboardInstructor(instructor);
        if (isSaved) {
            IO.println("Instructor onboarded successfully");
        } else {
            IO.println("Instructor onboarding failed");
        }
    }

    // admin option 4 - view instructor info
    public List<InstructorDto> getInstructorInfo() {
        return adminDao.getInstructorInfo();
    }

    // admin option 7 - delete a learner
    public void deleteLearner() {
        IO.println("Enter learner id to delete: ");
        // read id with nextLine
        int learnerId = Integer.parseInt(sc.nextLine().trim());
        boolean isDeleted = adminDao.deleteLearner(learnerId);
        if (isDeleted) {
            IO.println("Learner deleted");
        } else {
            IO.println("Learner not found / delete failed");
        }
    }

    public List<CourseDto> getCoursesSortedByFee() {
        return adminDao.getCourseSortedbyFee();
    }

    public List<CourseDto> getCoursesInfo() {
        return adminDao.getCourseInfo();
    }

    public List<LearnerDto> getLearnerInfo() {
        return adminDao.getLearnerInfo();
    }

    public List<CourseDto> getCourseInfoByDepartment() {
        return adminDao.getCourseInfoByDepartment();


    }

    public List<CourseDto> getCourseInfoWithSorting() {
        return adminDao.getCourseInfoWithSorting();
    }
}
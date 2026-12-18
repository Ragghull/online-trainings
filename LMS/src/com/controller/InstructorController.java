package com.controller;

import com.dao.InstructorDao;
import com.dao.impl.InstructorDaoImpl;
import com.dto.CourseDto;

import java.util.List;
import java.util.Scanner;

public class InstructorController {
    Scanner sc = new Scanner(System.in);
    // interface ref, impl object (polymorphism)
    InstructorDao instructorDao = new InstructorDaoImpl();

    // username of logged in instructor
    public void process(String username) {
        while (true) {
            IO.println("--------------Instructor Dashboard-----------");
            IO.println("1 to view my allocated courses");
            IO.println("0 to logout");
            IO.println("---------------------------------------------");
            int input;
            try {
                // nextLine + parseInt to avoid the nextInt newline problem
                input = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                // if user types letters
                IO.println("Invalid input, enter a number");
                continue; // show menu again
            }
            if (input == 0) break;

            switch (input) {
                // instructor option 1 - view my allocated courses
                case 1 -> {
                    List<CourseDto> list = instructorDao.getMyCourses(username);
                    if (list.isEmpty()) {
                        IO.println("No courses allocated to you yet");
                    } else {
                        list.forEach(System.out :: println);
                    }
                }
                default -> IO.println("Invalid input");
            }
        }
    }
}

package com.dto;

import java.time.LocalDate;

// dto for my enrolled courses
public record EnrolledCourseDto(
        int courseId,
        String courseName,
        LocalDate dateOfEnroll,
        double amountPaid,
        String coupon,
        int discount
) {
}

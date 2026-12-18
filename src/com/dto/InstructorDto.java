package com.dto;

// dto for instructor info
public record InstructorDto(
        int id,
        String name,
        double salary,
        String username,
        String email
) {
}

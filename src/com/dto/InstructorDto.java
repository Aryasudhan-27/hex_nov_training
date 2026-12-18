package com.dto;

public record InstructorDto(
        int id, String name,
        String department,
        String assigned_courses
) {
}

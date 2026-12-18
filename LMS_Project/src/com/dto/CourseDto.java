package com.dto;

public record CourseDto (int courseId, String courseName,
    double fee, String instructorName, String departmentName)
{
// its a record.so java automatically creates all fields.
}

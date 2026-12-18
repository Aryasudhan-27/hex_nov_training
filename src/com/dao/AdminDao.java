package com.dao;

import com.dto.CourseDto;
import java.util.List;

import com.dto.InstructorDto;
import com.dto.LearnerDto;
import com.repository.AdminRepository;

public interface AdminDao {
    List<CourseDto> getCourseInfo();
    List<LearnerDto> getLearnersInfo();
    List<InstructorDto> getInstructorInfo();

    List<CourseDto> getCourseInfoByDepartment();

    List<CourseDto> getCourseInfoWithSorting();

    boolean assignCourseToInstructor(long instructorId, long courseId);

    boolean onboardInstructor(String name, String username, String password);
}

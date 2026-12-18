package com.dao;

import com.dto.CourseDto;
import com.dto.CourseInstructorStatDto;
import com.exception.InvalidCredentialsException;
import com.model.Category;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public interface LearnerDao {
    Map<String, List<CourseDto>> viewCoursesByInstructorV1();
    List<CourseDto> getEnrolledCourses(String username);
    List<CourseInstructorStatDto> viewCoursesByInstructorV2();

    boolean enroll(
            String userName,
            long courseId,
            double amt_paid,
            String coupon,
            double discount) throws InvalidCredentialsException;

    boolean updateLearner(String name, long learnerId);

    boolean deleteLearner(long learnerId);

    boolean categoryStats();


}

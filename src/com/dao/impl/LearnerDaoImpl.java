package com.dao.impl;

import com.dao.LearnerDao;
import com.dto.CourseDto;
import com.dto.CourseInstructorStatDto;
import com.exception.InvalidCredentialsException;
import com.model.Category;
import com.repository.AdminRepository;
import com.repository.LearnerRepository;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class LearnerDaoImpl implements LearnerDao {

    AdminRepository adminRepository= new AdminRepository();
    LearnerRepository learnerRepository= new LearnerRepository(); //for enrolled courses in each learner
    @Override
    public Map<String, List<CourseDto>> viewCoursesByInstructorV1() {
        List<CourseDto> listCourses = adminRepository.getCourseInfo();

        return listCourses.stream()
                .collect(Collectors.groupingBy(CourseDto::instructorName));
    }

    @Override
    public List<CourseDto> getEnrolledCourses(String username) {
        List<CourseDto> enrolledcourses= learnerRepository.getEnrolledCourses(username);

        return learnerRepository.getEnrolledCourses(username);
    }

    @Override
    public List<CourseInstructorStatDto> viewCoursesByInstructorV2() {

        List<CourseInstructorStatDto> list= adminRepository.getCourseInstructorStat();
        return list;
    }

    @Override
    public boolean enroll(String userName, long courseId, double amt_paid, String coupon, double discount) throws InvalidCredentialsException {
        return learnerRepository.enroll(userName, courseId, amt_paid,coupon,discount);

    }

    @Override
    public boolean updateLearner(String name, long learnerId) {
        return  learnerRepository.updateLearner(name, learnerId);
    }

    @Override
    public boolean deleteLearner(long learnerId) {
        return learnerRepository.deleteLearner(learnerId);
    }

    @Override
    public boolean categoryStats() {
        return learnerRepository.categoryStats();
    }
}

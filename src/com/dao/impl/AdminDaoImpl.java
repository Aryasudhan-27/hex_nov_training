package com.dao.impl;

import com.dao.AdminDao;
import com.dto.CourseDto;
import com.dto.InstructorDto;
import com.dto.LearnerDto;
import com.repository.AdminRepository;
import com.utility.CourseSortUtility;

import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class AdminDaoImpl implements AdminDao {

    AdminRepository adminRepository = new AdminRepository();
    Scanner sc = new Scanner(System.in);

    @Override
    public List<CourseDto> getCourseInfo() {
        return adminRepository.getCourseInfo();
    }

    @Override
    public List<LearnerDto> getLearnersInfo() {
        return adminRepository.getLearnersInfo();
    }

    @Override
    public List<InstructorDto> getInstructorInfo() {
        return adminRepository.getInstructorInfo();
    }

    @Override
    public List<CourseDto> getCourseInfoByDepartment() {
        List<CourseDto> list = adminRepository.getCourseInfo();

        List<String> listDept = list.stream()
                .map(c -> c.departmentName())
                .distinct()
                .toList();

        int count = 1;
        for (String dept : listDept) {
            IO.println("press" + count++ + "for" + dept);
        }
        int input = sc.nextInt();
        if (input < 1 || input > listDept.size()) {
            IO.println("Invalid dept..");
            return List.of();
        }
        List<CourseDto> filteredList =
                list.stream()  // Only those elements that satisfy the condition stay in the list.
                        .filter(dto -> dto.departmentName().equals(listDept.get(input - 1)))
                        .toList();
        return filteredList;
    }

    @Override
    public List<CourseDto> getCourseInfoWithSorting() {
        List<CourseDto> list = adminRepository.getCourseInfo();
        IO.println("1 for Sorting by fee ASC");
        IO.println("2 for Sorting by fee DESC");
        IO.println("3 for Sorting by natural order of Id");
        IO.println("4. for Sorting by course name");
        int input = sc.nextInt();

        switch (input) {
            case 1 -> {
                IO.println("-----------All Courses sorted by fee ASC order---------");
                return list.stream()
                        .sorted(new CourseSortUtility())
                        .toList();
            }
            case 2 -> {
                return list.stream()
                        .sorted((CourseDto c1, CourseDto c2) -> { // here the compare logic of fee in DESC order must go
                            return (int) (c2.fee() - c1.fee());  //  400 300
                        })
                        .toList();
            }
            case 3 -> {
                return list.stream()
                        .sorted(Comparator.comparing(CourseDto::courseId))
                        .toList();
            }
            case 4 -> {
                return list.stream()
                        .sorted((CourseDto c1, CourseDto c2) -> c1.courseName().compareToIgnoreCase(c2.courseName()))
                        .toList();
            }
            default -> {
                IO.println("invalid input...");
                return List.of();
            }
        }
    }

    @Override
    public boolean assignCourseToInstructor(long instructorId, long courseId) {
        return adminRepository.assignCoursesToInstructor(instructorId, courseId);
    }

    @Override
    public boolean onboardInstructor(String name, String username, String password) {
        return adminRepository.onboardInstructor(name, username, password);

    }
}

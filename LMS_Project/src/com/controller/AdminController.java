package com.controller;

import com.dao.AdminDao;
import com.dao.impl.AdminDaoImpl;
import com.dto.CourseDto;
import com.dto.InstructorDto;
import com.dto.LearnerDto;

import java.util.List;
import java.util.Scanner;

public class AdminController {

    Scanner sc = new Scanner(System.in);
    AdminDao adminDao = new AdminDaoImpl();

    public void displayMenu(){
        IO.println("----------ADMIN------------");
        IO.println("1 to onboard instructor");
        IO.println("2 to view course info");
        IO.println("3 to view learner info");
        IO.println("4 to view instructor info");
        IO.println("5 to view course info for specific department");
        IO.println("6 to view course info with sorting options");
        IO.println("7. assign courses to instructor");
        IO.println("0 to Exit");
        IO.println("---------------------------");
    }

    public void onboardInstructor() {

        System.out.println("\n--- Instructor Onboarding ---");

        System.out.print("Enter instructor name: ");
        String name = sc.nextLine();

        System.out.print("Enter username: ");
        String username = sc.nextLine();

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        boolean status = adminDao.onboardInstructor(name, username, password);

        if (status) {
            System.out.println("Instructor onboarded successfully!");
        } else {
            System.out.println("Instructor onboarding failed!");
        }
    }

    public void assignCourseToInstructor() {

        System.out.print("Enter Instructor ID: ");
        long instructorId = sc.nextLong();

        System.out.print("Enter Course ID: ");
        long courseId = sc.nextLong();

        boolean status = adminDao.assignCourseToInstructor(instructorId, courseId);

        if (status) {
            System.out.println("Course assigned successfully!");
        } else {
            System.out.println("Course assignment failed!");
        }
    }

    public List<CourseDto> getCoursesInfo() {
        return adminDao.getCourseInfo();
    }

    public List<LearnerDto> getLearnersInfo(){
        return adminDao.getLearnersInfo();
    }

    public List<InstructorDto> getInstructorInfo(){
        return adminDao.getInstructorInfo();
    }

    public List<CourseDto> getCoursesInfoByDepartment() {
        return adminDao.getCourseInfoByDepartment();
    }

    public List<CourseDto> getCourseInfoWithSorting() {
        return adminDao.getCourseInfoWithSorting();
    }
}

package com.controller;


import com.dao.LearnerDao;
import com.dao.impl.LearnerDaoImpl;
import com.dto.CourseDto;
import com.dto.CourseInstructorStatDto;
import com.exception.InvalidCredentialsException;
import com.model.Category;
import com.model.Product;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class LearnerController {
    Scanner sc= new Scanner(System.in);
    LearnerDao learnerdao= new LearnerDaoImpl();

    public void process(String username){
        while(true) {
            IO.println("--------------Learner Dashboard-----------");
            IO.println("1 to see all enrolled courses");
            IO.println("2 to enroll in a course");
            IO.println("3. View Courses by Instructor");
            IO.println("4. view courses & instructor stat");
            IO.println("5. Update learner profile");
            IO.println("6. delete learner profile");
            IO.println("7. view category & product stats");
            IO.println("0. Exit");
            IO.println("------------------------------------------");
            int input = sc.nextInt();
            if (input == 0) break;

            switch (input) {
                case 1 -> {
                    List<CourseDto> list = learnerdao.getEnrolledCourses(username);
                    list.forEach(System.out::println);
                }
                case 2 -> {
                    sc.nextLine();
                    try {
                        System.out.println("Course Enrollment");

                        System.out.print("Enter Course ID: ");
                        long courseId = sc.nextLong();

                        System.out.print("Enter Amount Paid: ");
                        double amountPaid = sc.nextDouble();

                        sc.nextLine();

                        System.out.print("Enter Coupon Code: ");
                        String coupon = sc.nextLine();

                        if (coupon.isBlank()) {
                            coupon = null;
                        }

                        System.out.print("Enter Discount: ");
                        double discount = sc.nextDouble();

                        boolean result = learnerdao.enroll(
                                username,
                                courseId,
                                amountPaid,
                                coupon,
                                discount
                        );

                        if (result) {
                            IO.println("succesfully enrolled");
                        } else {
                            IO.println("enrollment failed");
                        }
                    } catch (InvalidCredentialsException e) {
                        IO.println(e.getMessage());
                    }
                }
                case 3 -> {
                    Map<String, List<CourseDto>> map = learnerdao.viewCoursesByInstructorV1();
                    for (String key : map.keySet()) { // key is instructor_name
                        IO.println("Instructor: " + key.toUpperCase());
                        List<CourseDto> list = map.get(key);
                        IO.println("--courses taught by instructor " + key);
                        list.forEach(System.out::println);
                    }
                }
                case 4 -> {
                    List<CourseInstructorStatDto> listDto = learnerdao.viewCoursesByInstructorV2();
                    listDto.forEach(System.out::println);
                }

                case 5->{
                    sc.nextLine();

                    IO.println("enter new name:");
                    String name= sc.nextLine();

                    IO.println("enter learner ID:");
                    long learnerId = sc.nextLong();

                    boolean result= learnerdao.updateLearner(name, learnerId);

                    if(result){
                        IO.println("updated sucessfully!...");
                    }
                    else{
                        IO.println("updation failed...");
                    }
                }
                case 6->{
                    sc.nextLine();
                    IO.println("enter the learner id to delete:");
                    long learnerId= sc.nextLong();

                    boolean result= learnerdao.deleteLearner(learnerId);
                    if(result){
                        IO.println("deleted successfully...");
                    }
                    else{
                        IO.println("deletion failed...");
                    }
                }
                case 7->{
                    IO.println("Here the stats of products:");
                    boolean result = learnerdao.categoryStats();
                    if(result){
                        IO.println("succesfully fetched...");
                    }
                    else {
                        IO.println("invalid inputs, try again...");
                    }

                }
                default -> {
                    IO.println("Invalid input");
                }
            }
        }
    }
}


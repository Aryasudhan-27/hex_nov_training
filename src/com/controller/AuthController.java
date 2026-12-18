package com.controller;

import com.dao.AuthDao;
import com.dao.impl.AuthDaoImpl;
import com.enums.Role;
import com.exception.InvalidCredentialsException;
import com.model.Contact;
import com.model.Instructor;
import com.model.Learner;
import com.model.User;
import com.dto.CourseDto;
import com.dto.LearnerDto;
import com.dto.InstructorDto;

import java.util.List;
import java.util.Scanner;

public class AuthController { // where all the authentication takes place.
    AuthDao authDao = new AuthDaoImpl();
    Scanner sc = new Scanner(System.in);
    AdminController adminController = new AdminController();
    LearnerController learnercontroller = new LearnerController();

    public void displayMenu() {
        IO.println("----------LOGIN------------");
        IO.println("1 to Login");
        IO.println("2 to SignUp");
        IO.println("0 to Exit");
        IO.println("---------------------------");
    }

    public void login() {
        IO.println("Username:");
        String username = sc.next();
        IO.println("Password:");
        String password = sc.next();
        try {
            Role role = authDao.login(username, password);
            IO.println("Welcome " + username);
            IO.println("Menu of " + role + " will be displayed");

            switch (role) {
                case Role.LEARNER -> {
                    learnercontroller.process(username);
                }
                case Role.INSTRUCTOR -> {
                }
                case Role.ADMIN -> {
                    while (true) {
                        adminController.displayMenu();
                        int input = sc.nextInt();
                        if (input == 0)
                            break;
                        switch (input) {
                            case 1 -> {
                                // instructor signup
                                adminController.onboardInstructor();
                                break;
                            }
                            case 2 -> {
                                List<CourseDto> list = adminController.getCoursesInfo();
                                list.forEach(System.out::println);
                                break;
                            }
                            case 3 -> {
                                List<LearnerDto> list = adminController.getLearnersInfo();
                                list.forEach(System.out::println);
                                break;
                            }
                            case 4 -> {
                                List<InstructorDto> list = adminController.getInstructorInfo();
                                list.forEach(System.out::println);
                                break;
                            }
                            case 5 -> {
                                List<CourseDto> list = adminController.getCoursesInfoByDepartment();
                                list.forEach(System.out::println);
                            }
                            case 6 -> {
                                List<CourseDto> list = adminController.getCourseInfoWithSorting();
                                list.forEach(System.out::println);
                            }
                            case 7->{
                                adminController.assignCourseToInstructor();
                            }
                            default -> {
                                IO.println("invalid input, try again");
                            }
                        }
                    }
                }
            }
        } catch (InvalidCredentialsException e) {
            IO.println(e.getMessage());
        }
    }

    public void signUp() {
        IO.println("Enter name: ");
        String name = sc.nextLine();
        IO.println("Enter username: ");
        String username = sc.nextLine();
        IO.println("Enter password: ");
        String password = sc.nextLine();
        IO.println("Enter primary contact: ");
        String phone = sc.nextLine();
        IO.println("Enter main email: ");
        String email = sc.nextLine();
        // skipping address as address_id can be null

        // prepare objects and give objects to dao
        User user = new User(username, password, Role.LEARNER, true);
        Contact contact = new Contact();
        contact.setPrimaryContact(phone);
        contact.setPrimaryEmail(email);

        Learner learner = new Learner();
        learner.setName(name);
        learner.setUser(user);
        learner.setContact(contact);

        authDao.signUp(learner);
    }
}

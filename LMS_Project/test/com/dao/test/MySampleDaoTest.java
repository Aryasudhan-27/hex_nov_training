package com.dao.test;

import com.dao.MySampleDao;
import com.dao.impl.MySampleDaoImpl;
import com.enums.SortDirection;
import com.exception.InvalidInputException;
import com.exception.InvalidListException;
import com.model.Student;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

public class MySampleDaoTest {
    MySampleDao dao= new MySampleDaoImpl();
    List<Student> list;
    Student s1;
    Student s2;
    Student s3;
    Student s4;
    Student s5;

    @BeforeEach
    public void init(){
        s1= new Student(1,23,"harry", "london");
        s2= new Student(2,22,"ronald", "surrey");
        s3= new Student(3,21,"hermonie", "london");
        s4= new Student(4,25,"draco", "manchester");
        s5= new Student(5,20,"ginni", "surrey");
        list= Arrays.asList(s1,s2,s3,s4,s5);

    }

    @Test
    public void sum(){
        Assertions.assertEquals(9, dao.sum(4,5));
        Assertions.assertEquals(-1, dao.sum(4,-5));
        Assertions.assertEquals(-9, dao.sum(-4,-5));

    }

    @Test
    public void computeGrade(){
        //UC 1
        Assertions.assertEquals("List cannot be empty or null",
                Assertions.assertThrows(InvalidListException.class,
                        ()-> dao.computeGrade(null))
                        .getMessage());

        Assertions.assertEquals("List cannot be empty or null" ,
                Assertions.assertThrows(InvalidListException.class,
                                ()-> dao.computeGrade(List.of()))
                        .getMessage());

        //UC 2
        List<Double> list1 = List.of(75d,86d);
        List<Double> list2 = List.of(75d,86d,54D,65D,34D,90D,54D,67D,54D);

        Assertions.assertEquals("There shd be min 3 subject and max 7 subjects" ,
                Assertions.assertThrows(InvalidInputException.class,
                                ()-> dao.computeGrade(list2))
                        .getMessage());

        Assertions.assertEquals("There shd be min 3 subject and max 7 subjects" ,
                Assertions.assertThrows(InvalidInputException.class,
                                ()-> dao.computeGrade(list1))
                        .getMessage());

        //UC 3
        List<Double> list3 = List.of(75d,86d, -45d);
        List<Double> list4 = List.of(75d,86d,54D,65D, 101d);

        Assertions.assertEquals("Marks of each subject shd be between 0-100" ,
                Assertions.assertThrows(InvalidInputException.class,
                                ()-> dao.computeGrade(list3))
                        .getMessage());

        Assertions.assertEquals("Marks of each subject shd be between 0-100" ,
                Assertions.assertThrows(InvalidInputException.class,
                                ()-> dao.computeGrade(list4))
                        .getMessage());

        //UC 4 - checking for A grade
        List<Double> list5 = List.of(75d,86d,84D,65D );
        Assertions.assertEquals("A", dao.computeGrade(list5));

        //UC 5 - checking for grade B
        List<Double> list6 = List.of(75d,86d,54D,65D );
        Assertions.assertEquals("B", dao.computeGrade(list6));

        // UC 6: checking for grade (C)
        List<Double> list7 = List.of(55d,56d,54D,65D );
        Assertions.assertEquals("C", dao.computeGrade(list7));
    }

    @Test
    public void getCityFromStudentList() {
        //UC 1
        Assertions.assertEquals("List cannot be null or empty",
                Assertions.assertThrows(InvalidListException.class,
                                () -> dao.getCityFromStudentList(null))
                        .getMessage());

        //functions
        List<String> cities = Arrays.asList("london", "surrey", "manchester");
        dao.getCityFromStudentList(list);
        Assertions.assertEquals(cities, dao.getCityFromStudentList(list));
    }

        @Test
        public void countStudentsByCity() {
            // UC: validation

            // functional UC
            Assertions.assertEquals(2, dao.countStudentByCity(list, "london"));
            Assertions.assertEquals(1, dao.countStudentByCity(list, "manchester"));
            Assertions.assertEquals(2, dao.countStudentByCity(list, "surrey"));
            Assertions.assertEquals(0, dao.countStudentByCity(list, "new york"));
        }


        @Test
        public void sortStudentByAge(){
            // UC 1: validation

            // UC: 2 : SORT by ASC
            List<Student> expectedAscList = Arrays.asList(s5,s3,s2,s1,s4);
            Assertions.assertEquals(expectedAscList, dao.sortStudentByAge(list, SortDirection.ASC));

            // UC 3: Sort by descending
            Assertions.assertEquals(expectedAscList.reversed(), dao.sortStudentByAge(list, SortDirection.DESC));
        }

        @AfterEach // after each test case
        public void destroy() {
            // making null makes object eligible for garbage collector System.gc()
            s1 = null;
            s2 = null;
            s3 = null;
            s4 = null;
            s5 = null;
            list = null;
        }
    }
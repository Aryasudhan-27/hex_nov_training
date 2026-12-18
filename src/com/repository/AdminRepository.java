package com.repository;

import com.dto.CourseDto;
import com.dto.CourseInstructorStatDto;
import com.dto.InstructorDto;
import  com.dto.LearnerDto;
import com.model.Instructor;
import com.utility.DBConnection;
import org.mockito.internal.creation.bytebuddy.ClinitSuppressionTransformer;

import java.sql.SQLException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.util.ArrayList;
import java.util.List;

    public class AdminRepository {

        public List<CourseDto> getCourseInfo() {
            List<CourseDto> list = new ArrayList<>();

            String sql = """
            SELECT
                c.id AS course_id,
                c.name AS course_name,
                c.fee,
                i.name AS instructor_name,
                d.name AS department_name
            FROM course c
            JOIN instructor i
                ON c.instructor_id = i.id
            JOIN department d
                ON c.department_id = d.id
            """;

            try (Connection con = DBConnection.dbConnect();
                 PreparedStatement stmt = con.prepareStatement(sql);
                 ResultSet rst = stmt.executeQuery()) {

                while (rst.next()) {

                    CourseDto dto = new CourseDto(
                            rst.getInt("course_id"),
                            rst.getString("course_name"),
                            rst.getDouble("fee"),
                            rst.getString("instructor_name"),
                            rst.getString("department_name")
                    );

                    list.add(dto);
                }

            } catch (SQLException e) {
                System.out.println("Operation denied");
                e.printStackTrace();
            }

            return list;
        }

        public List<LearnerDto> getLearnersInfo() {

            List<LearnerDto> list = new ArrayList<>();

            String sql = """
            SELECT
                l.id AS id,
                l.name AS name,
                u.username AS username,
                c.main_email AS email,
                COALESCE(a.city, 'Not Provided') AS city
            FROM learner l
            LEFT JOIN user u
                ON l.user_id = u.id
            LEFT JOIN contact c
                ON l.contact_id = c.id
            LEFT JOIN address a
                ON l.address_id = a.id
            """;

            try (Connection con = DBConnection.dbConnect();
                 PreparedStatement stmt = con.prepareStatement(sql);
                 ResultSet rst = stmt.executeQuery()) {

                while (rst.next()) {

                    LearnerDto dto = new LearnerDto(
                            rst.getInt("id"),
                            rst.getString("name"),
                            rst.getString("username"),
                            rst.getString("email"),
                            rst.getString("city")
                    );

                    list.add(dto);
                }

            } catch (SQLException e) {
                System.out.println("Operation denied");
                e.printStackTrace();
            }
            return list;
        }

        public List<InstructorDto> getInstructorInfo() {

            List<InstructorDto> list = new ArrayList<>();

            String sql = """
            SELECT
                i.id AS instr_id,
                i.name AS instr_name,
                d.name AS dept_name,
                GROUP_CONCAT(DISTINCT c.name) AS assigned_courses
            FROM instructor i
            JOIN course c
                ON i.id = c.instructor_id
            JOIN department d
                ON c.department_id = d.id
            GROUP BY i.id, i.name, d.name
            """;

            try (Connection con = DBConnection.dbConnect();
                 PreparedStatement stmt = con.prepareStatement(sql);
                 ResultSet rst = stmt.executeQuery()) {

                while (rst.next()) {

                    InstructorDto dto = new InstructorDto(
                            rst.getInt("instr_id"),
                            rst.getString("instr_name"),
                            rst.getString("dept_name"),
                            rst.getString("assigned_courses")
                    );

                    list.add(dto);
                }

            } catch (SQLException e) {
                System.out.println("Operation denied");
                e.printStackTrace();
            }

            return list;
        }

        public List<CourseInstructorStatDto> getCourseInstructorStat () {
            List<CourseInstructorStatDto> list=
                        new ArrayList<>();

            try(Connection
                        con=
                        DBConnection.dbConnect()){
                String sql
                        =
                        """
                    select i. name, count(c.id) as num_of_courses
                    from course c
                    JOIN instructor i ON c. instructor_id = i.id
                    group by i.name
                    """;
                PreparedStatement stmt= con.prepareStatement(sql);
                ResultSet rst= stmt.executeQuery();

                while (rst.next()){
                    CourseInstructorStatDto dto= new CourseInstructorStatDto(
                            rst.getString("name"),
                            rst.getInt("num_of_courses")
                    );
                    list.add(dto);
                }
            }
            catch(
                Exception e){
                e.printStackTrace();
                IO.println(e.getMessage());
            }
            return list;
        }

        public boolean assignCoursesToInstructor(long instructorId, long courseId) {

            String sql = "UPDATE course SET instructor_id = ? WHERE id = ?";

            try (Connection con = DBConnection.dbConnect();
                 PreparedStatement stmt = con.prepareStatement(sql)) {

                stmt.setLong(1, instructorId);
                stmt.setLong(2, courseId);

                return stmt.executeUpdate() > 0;

            } catch (SQLException e) {
                e.printStackTrace();
            }

            return false;
        }
        //1.to onboarding instructor
        public boolean onboardInstructor(String name, String username, String password) {

            String userSql = """
            INSERT INTO user (username, password, role, is_active)
            VALUES (?, ?, 'INSTRUCTOR', 1)
            """;

            String instructorSql = """
            INSERT INTO instructor (name)
            VALUES (?)
            """;

            try (Connection connection = DBConnection.dbConnect()) {

                connection.setAutoCommit(false);

                try (PreparedStatement userPs = connection.prepareStatement(userSql);
                     PreparedStatement instructorPs = connection.prepareStatement(instructorSql)) {

                    userPs.setString(1, username);
                    userPs.setString(2, password);
                    userPs.executeUpdate();

                    instructorPs.setString(1, name);
                    instructorPs.executeUpdate();

                    connection.commit();

                    return true;

                } catch (SQLException e) {

                    connection.rollback();
                    throw e;
                }
            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
            return false;
        }
    }


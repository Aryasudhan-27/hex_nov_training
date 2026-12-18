package com.repository;

import com.dto.CourseDto;
import com.exception.InvalidCredentialsException;
import com.utility.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LearnerRepository {
    public List<CourseDto> getEnrolledCourses(String username) {
        List<CourseDto> list = new ArrayList<>();
        try (Connection con = DBConnection.dbConnect()) {
            String sql = """
                    SELECT
                    c.id AS course_id,
                    c.name AS name,
                    c.fee AS course_fee,
                    i.name AS instructor_name,
                    d.name AS department_name
                    FROM learner_course lc
                    JOIN learner l ON lc.learner_id = l.id
                    JOIN `user` u ON l.user_id = u.id
                    JOIN course c ON lc.course_id = c.id
                    JOIN instructor i ON c.instructor_id = i.id
                    JOIN department d ON c.department_id = d.id
                    WHERE u.username = ?
                    """;
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setString(1, username);
            ResultSet rst = stmt.executeQuery();
            while (rst.next()) {
                CourseDto dto = new CourseDto(
                        rst.getInt("course_id"),
                        rst.getString("name"),
                        rst.getDouble("course_fee"),
                        rst.getString("instructor_name"),
                        rst.getString("department_name")
                );
                list.add(dto);
            }
        } catch (SQLException e) {
            System.out.println("Operation denied");
            // e.printStackTrace();
        }
        return list;
    }

    public boolean enroll(String userName, long courseId, double amtPaid, String coupon, double discount) throws InvalidCredentialsException {
        String sql = "{ CALL enroll (?,?,?,?,?)}"; //procedure call
        try (Connection con = DBConnection.dbConnect()) {
            CallableStatement callableStatement = con.prepareCall(sql);
            callableStatement.setString(1, userName);
            callableStatement.setLong(2, courseId);
            callableStatement.setDouble(3, amtPaid);
            callableStatement.setString(4, coupon);
            callableStatement.setDouble(5, discount);

            return callableStatement.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new InvalidCredentialsException("invalid credentials");
        }
    }

    public boolean updateLearner(String name, long learnerId) {

        try (Connection con = DBConnection.dbConnect()) {
            String sql = """
                
                    UPDATE learner
                                    SET name = ?
                                    WHERE id = ?
                           """;
        PreparedStatement stmt= con.

            prepareStatement(sql);

        stmt.
            setString(1
            , name); stmt.setLong(2,

            learnerId)
        ; return  stmt.executeUpdate() > 0;
    }
        catch(SQLException e){
            IO.println(e.getMessage());
        }
        return false;
}

    public boolean deleteLearner(long learnerId) {
        try (Connection con = DBConnection.dbConnect()) {
            String sql = """
                    DELETE from learner
                    where id= ?
                    """;
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setLong(1 , learnerId);

            return stmt.executeUpdate()>0;
        }
    catch(
    SQLException e){
        IO.println(e.getMessage());
    }
        return false;
}

    public boolean categoryStats() {
        ArrayList<String> list= new ArrayList<>();
        String sql= """
                select c.name AS category_name,
                COUNT(p.id) AS number_of_products
                from category c
                left join product p
                on c.id=p.category_id
                GROUP BY c.id, c.name
                """;

        try(Connection con= DBConnection.dbConnect()){
            PreparedStatement stmt = con.prepareStatement(sql);
            ResultSet rst= stmt.executeQuery();

            while (rst.next()){
                String category = rst.getString("category_name");
                int count = rst.getInt("number_of_products");

                list.add(category + "\t"+ count);
            }
            for(String s : list){
                IO.println(s);
            }
            con.close();
            return true;
        }
        catch (SQLException e){
            e.printStackTrace();
            IO.println("error"+ e.getMessage());
        }
        return false;
    }
}
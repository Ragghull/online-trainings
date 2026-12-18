package com.repository;

import com.dto.EnrolledCourseDto;
import com.dto.ProductDto;
import com.exception.EnrollmentException;
import com.utility.DBConnection;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class LearnerRepository {

    // learner option 1 - see my enrolled courses
    public List<EnrolledCourseDto> getMyCourses(String username) {
        List<EnrolledCourseDto> list = new ArrayList<>();

        // try with resources - connection closes automatically
        try (Connection con = DBConnection.dbConnect()) {
            // join to reach username
            // coalesce shows None / 0 when no coupon
            String sql = """
                    select c.id as course_id,
                    c.name as course_name,
                    lc.date_of_enroll,
                    lc.amount_paid,
                    COALESCE(lc.coupon, 'None') as coupon,
                    COALESCE(lc.discount, 0) as discount
                    from learner_course lc
                    JOIN learner l ON lc.learner_id = l.id
                    JOIN user u ON l.user_id = u.id
                    JOIN course c ON lc.course_id = c.id
                    WHERE u.username = ?
                    """;
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setString(1, username);
            ResultSet rst = stmt.executeQuery();
            while (rst.next()) {
                EnrolledCourseDto dto = new EnrolledCourseDto(
                        rst.getInt("course_id"),
                        rst.getString("course_name"),
                        rst.getDate("date_of_enroll").toLocalDate(), // sql date to LocalDate
                        rst.getDouble("amount_paid"),
                        rst.getString("coupon"),
                        rst.getInt("discount")
                );
                list.add(dto);
            }
        } catch (SQLException e) {
            IO.println("Operation denied " + e.getMessage());
        }
        return list;
    }

    // learner option 2 - enroll in a course
    public double enroll(String username, int courseId, String coupon) {
        try (Connection con = DBConnection.dbConnect()) {
            // calling enroll procedure - 3 IN and 1 OUT param
            String sql = "{CALL enroll(?,?,?,?)}";
            CallableStatement cs = con.prepareCall(sql);
            cs.setString(1, username);                   // IN p_username
            cs.setInt(2, courseId);                      // IN p_course_id
            cs.setString(3, coupon); // IN p_coupon
            cs.registerOutParameter(4, Types.DOUBLE); // OUT p_amount_paid
            cs.execute();
            return cs.getDouble(4); // amount paid
        } catch (SQLException e) {
            // procedure errors come as SQLException
            throw new EnrollmentException(e.getMessage());
        }
    }

    // learner option 5 - update my profile
    public boolean updateProfile(String username, String name, String phone, String email) {
        try (Connection con = DBConnection.dbConnect()) {
            // update learner and contact in one query using join
            String sql = """
                    UPDATE learner l
                    JOIN user u ON l.user_id = u.id
                    JOIN contact c ON l.contact_id = c.id
                    SET l.name = ?, c.primary_contact = ?, c.main_email = ?
                    WHERE u.username = ?
                    """;
            PreparedStatement pstmt = con.prepareStatement(sql);
            pstmt.setString(1, name);
            pstmt.setString(2, phone);
            pstmt.setString(3, email);
            pstmt.setString(4, username);
            // executeUpdate returns no. of rows updated
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            IO.println("Operation denied " + e.getMessage());
            return false;
        }
    }

    // learner option 6 - see all the products with their category name
    public List<ProductDto> getAllProducts() {
        List<ProductDto> list = new ArrayList<>();

        try (Connection con = DBConnection.dbConnect()) {
            // table names are Product and Category
            // alias names because both tables have id and name
            // left join to show all products
            String sql = """
                    select p.id as id,
                    p.name as product_name,
                    p.price as price,
                    COALESCE(c.name, 'No category') as category_name
                    from Product p
                    LEFT JOIN Category c ON p.category_id = c.category_id
                    """;
            PreparedStatement stmt = con.prepareStatement(sql);
            ResultSet rst = stmt.executeQuery();
            while (rst.next()) {
                ProductDto dto = new ProductDto(
                        rst.getInt("id"),
                        rst.getString("product_name"),
                        rst.getDouble("price"),
                        rst.getString("category_name")
                );
                list.add(dto);
            }
        } catch (SQLException e) {
            IO.println("Operation denied " + e.getMessage());
        }
        return list;
    }
}

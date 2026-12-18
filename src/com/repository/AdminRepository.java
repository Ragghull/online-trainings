package com.repository;

import com.dto.CourseDto;
import com.dto.CourseInstructorStatDto;
import com.dto.InstructorDto;
import com.dto.LearnerDto;
import com.model.Contact;
import com.model.Instructor;
import com.model.User;
import com.utility.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AdminRepository {

    public List<CourseDto> getCourseInfo() {
        List<CourseDto> list = new ArrayList<>();
        try(Connection con = DBConnection.dbConnect()){
            String sql = """
                    select c.id as course_id,
                    c.name as course_name,
                    c.fee,
                    i.name as instructor_name,
                    d.name as department_name
                    from course c
                    JOIN instructor i ON c.instructor_id = i.id
                    JOIN department d ON c.department_id = d.id
                    """;

            PreparedStatement stmt = con.prepareStatement(sql);
            ResultSet rst = stmt.executeQuery();
            while(rst.next()){
                CourseDto dto = new CourseDto(
                        rst.getInt("course_id"),
                        rst.getString("course_name"),
                        rst.getDouble("fee"),
                        rst.getString("instructor_name"),
                        rst.getString("department_name")
                );
                list.add(dto);
            }
        }
        catch(SQLException e){
            System.out.println("Operation denied");
            // e.printStackTrace();
        }
        return list;
    }

    public List<LearnerDto> getLearnerInfo() {
        List<LearnerDto> list = new ArrayList<>();

        try(Connection con = DBConnection.dbConnect()){
            String sql= """
                    select l.id as id,
                    l.name as name,
                    u.username as username,
                    c.main_email as email,
                    coalesce(a.city , 'Not Provided') as city
                    from learner l
                    LEFT JOIN user u ON l.user_id = u.id
                    LEFT JOIN contact c ON l.contact_id = c.id
                    LEFT JOIN address a ON l.address_id = a.id;
                    """;
            PreparedStatement stmt = con.prepareCall(sql);
            ResultSet rst =  stmt.executeQuery();
            while(rst.next()){
                LearnerDto dto = new LearnerDto(
                        rst.getInt("id"),
                        rst.getString("name"),
                        rst.getString("username"),
                        rst.getString("email"),
                        rst.getString("city")
                );
                list.add(dto);
            }
        }
        catch(SQLException e){
            System.out.println("Operation denied");
            e.printStackTrace();

        }
        return list;
    }

    public List<CourseInstructorStatDto> getCourseInstructorStat()  {
        List<CourseInstructorStatDto> list = new ArrayList<>();

        try(Connection con = DBConnection.dbConnect()) {
            String sql = """
                    select i.name, count(c.id) as num_of_courses
                    from course c
                    JOIN instructor i ON c.instructor_id = i.id
                    group by i.name
                    """;
            PreparedStatement stmt = con.prepareStatement(sql);
            ResultSet rst =  stmt.executeQuery();
            while(rst.next()){
                CourseInstructorStatDto dto = new CourseInstructorStatDto(
                        rst.getString("name"),
                        rst.getInt("num_of_courses")
                );
                list.add(dto);
            }

        }
        catch(Exception e){
            e.printStackTrace();
            System.out.println(e.getMessage());
        }
        return list;
    }

    // admin option 4 - view instructor info
    public List<InstructorDto> getInstructorInfo() {
        List<InstructorDto> list = new ArrayList<>();

        try(Connection con = DBConnection.dbConnect()){
            // left join because old instructors have no user / contact
            String sql = """
                    select i.id as id,
                    i.name as name,
                    i.salary as salary,
                    COALESCE(u.username, 'No login') as username,
                    COALESCE(c.main_email, 'Not Provided') as email
                    from instructor i
                    LEFT JOIN user u ON i.user_id = u.id
                    LEFT JOIN contact c ON i.contact_id = c.id
                    """;
            PreparedStatement stmt = con.prepareStatement(sql);
            ResultSet rst = stmt.executeQuery();
            while(rst.next()){
                InstructorDto dto = new InstructorDto(
                        rst.getInt("id"),
                        rst.getString("name"),
                        rst.getDouble("salary"),
                        rst.getString("username"),
                        rst.getString("email")
                );
                list.add(dto);
            }
        }
        catch(SQLException e){
            System.out.println("Operation denied");
        }
        return list;
    }

    // admin option 1 - onboard instructor
    public boolean onboardInstructor(Instructor instructor) {
        try(Connection con = DBConnection.dbConnect()){
            try {
                // Step 0. set autocommit=0
                con.setAutoCommit(false);

                // Step 1. insert user and read its id given by DB
                String sql = "insert into user(username, password, role, is_active) " +
                        "values (?, ?, ?, ?)";
                PreparedStatement pstmt = con.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
                User user = instructor.getUser();
                pstmt.setString(1, user.getUsername());
                pstmt.setString(2, user.getPassword());
                pstmt.setString(3, user.getRole().toString());
                pstmt.setBoolean(4, user.isActive());
                pstmt.executeUpdate();
                ResultSet rst = pstmt.getGeneratedKeys();
                rst.next();
                long userId = rst.getLong(1);

                // Step 2. insert contact and read its id given by DB
                sql = "insert into contact(primary_contact, main_email) " +
                        "values (?, ?)";
                pstmt = con.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
                Contact contact = instructor.getContact();
                pstmt.setString(1, contact.getPrimaryContact());
                pstmt.setString(2, contact.getPrimaryEmail());
                pstmt.executeUpdate();
                rst = pstmt.getGeneratedKeys();
                rst.next();
                long contactId = rst.getLong(1);

                // Step 3. insert instructor using ids of user and contact -- commit
                sql = "insert into instructor(name, salary, user_id, contact_id) " +
                        "values (?, ?, ?, ?)";
                pstmt = con.prepareStatement(sql);
                pstmt.setString(1, instructor.getName());
                pstmt.setDouble(2, instructor.getSalary());
                pstmt.setLong(3, userId);
                pstmt.setLong(4, contactId);
                pstmt.executeUpdate();

                con.commit();
                return true;
            }
            catch(SQLException e){
                // rollback if any insert fails
                con.rollback();
                IO.println("Onboarding failed: " + e.getMessage());
                return false;
            }
        }
        catch(SQLException e){
            IO.println("Operation denied " + e.getMessage());
            return false;
        }
    }

    // admin option 7 - delete a learner
    // delete order: learner_course -> learner -> contact -> user (child first because of foreign keys)
    // transaction: all deletes happen or none
    public boolean deleteLearner(int learnerId) {
        try(Connection con = DBConnection.dbConnect()){
            try {
                con.setAutoCommit(false); // start transaction

                // (1) get user_id and contact_id of the learner
                String sql = "select user_id, contact_id from learner where id = ?";
                PreparedStatement pstmt = con.prepareStatement(sql);
                pstmt.setInt(1, learnerId);
                ResultSet rst = pstmt.executeQuery();
                if (!rst.next()) {
                    con.rollback();
                    IO.println("Learner not found");
                    return false;
                }
                int userId = rst.getInt("user_id");
                int contactId = rst.getInt("contact_id");

                // (2) delete enrollments first (child table)
                sql = "delete from learner_course where learner_id = ?";
                pstmt = con.prepareStatement(sql);
                pstmt.setInt(1, learnerId);
                pstmt.executeUpdate();

                // (3) delete learner
                sql = "delete from learner where id = ?";
                pstmt = con.prepareStatement(sql);
                pstmt.setInt(1, learnerId);
                pstmt.executeUpdate();

                // (4) delete contact
                sql = "delete from contact where id = ?";
                pstmt = con.prepareStatement(sql);
                pstmt.setInt(1, contactId);
                pstmt.executeUpdate();

                // (5) delete user
                sql = "delete from user where id = ?";
                pstmt = con.prepareStatement(sql);
                pstmt.setInt(1, userId);
                pstmt.executeUpdate();

                con.commit();
                return true;
            }
            catch(SQLException e){
                // rollback if any delete fails
                con.rollback();
                IO.println("Delete failed: " + e.getMessage());
                return false;
            }
        }
        catch(SQLException e){
            IO.println("Operation denied " + e.getMessage());
            return false;
        }
    }
}
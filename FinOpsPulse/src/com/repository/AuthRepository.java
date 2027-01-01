package com.repository;

import com.enums.Role;
import com.exception.InvalidCredentialsException;
import com.utility.DBConnection;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import com.exception.SignUpException;
import com.model.Team;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

// SQL for login and sign up
public class AuthRepository {

    // Calls the login procedure and returns the role of the user
    public Role login(String username, String password) {
        try (Connection con = DBConnection.dbConnect()) {   // connection closes automatically
            String sql = "{CALL login(?,?,?)}";
            CallableStatement cs = con.prepareCall(sql);   // CallableStatement is used to call a procedure
            cs.setString(1, username);
            cs.setString(2, password);
            cs.registerOutParameter(3, Types.VARCHAR);   // 3rd value comes back from the procedure (OUT)
            cs.execute();   // runs the procedure
            String role = cs.getString(3);   // reads the role that came back
            return Role.valueOf(role);   // changes text to enum
        } catch (SQLException e) {   // the procedure gave an error, so login is wrong
            throw new InvalidCredentialsException("Invalid credentials");
        }
    }


    // Saves user, contact and team in one transaction
    // Transaction = all 3 are saved or nothing is saved
    public void signUp(Team team) {
        try (Connection con = DBConnection.dbConnect()) {
            con.setAutoCommit(false);   // starts the transaction
            try {
                // 1. save the user
                PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO user(username, password, role) VALUES (?,?,?)",
                        Statement.RETURN_GENERATED_KEYS);   // asks MySQL for the new id
                ps.setString(1, team.getUser().getUsername());
                ps.setString(2, team.getUser().getPassword());
                ps.setString(3, team.getUser().getRole().name());
                ps.executeUpdate();
                ResultSet rs = ps.getGeneratedKeys();   // holds the new id
                rs.next();   // moves to the first row, because rs starts before it
                long userId = rs.getLong(1);   // id of the new user

                // 2. save the contact
                ps = con.prepareStatement(
                        "INSERT INTO contact(primary_contact, main_email) VALUES (?,?)",
                        Statement.RETURN_GENERATED_KEYS);
                ps.setString(1, team.getContact().getPrimaryContact());
                ps.setString(2, team.getContact().getMainEmail());
                ps.executeUpdate();
                rs = ps.getGeneratedKeys();
                rs.next();
                long contactId = rs.getLong(1);   // id of the new contact

                // 3. save the team, it needs both ids
                ps = con.prepareStatement(
                        "INSERT INTO team(team_name, user_id, contact_id) VALUES (?,?,?)");
                ps.setString(1, team.getTeamName());
                ps.setLong(2, userId);
                ps.setLong(3, contactId);
                ps.executeUpdate();

                con.commit();   // everything worked, save all
            } catch (SQLException e) {
                con.rollback();   // something failed, undo all
                throw e;
            }
        } catch (SQLException e) {
            throw new SignUpException("Sign up failed: " + e.getMessage());
        }
    }
}

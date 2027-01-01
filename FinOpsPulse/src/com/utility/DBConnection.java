package com.utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


// Opens the MySQL connection for the whole project
public class DBConnection {

    static Connection con;

    // static = we can call it without creating an object
    public static Connection dbConnect() {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");   // loads the MySQL driver
            IO.println("Driver loaded...");
        } catch (ClassNotFoundException e) {   // the MySQL jar is missing
            IO.println("Driver issue " + e.getMessage());
        }

        try {
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/finops",   // server, port and database name
                    "root",   // MySQL username
                    "");   // MySQL password
            IO.println("Connection established at loc: " + con);
        } catch (SQLException e) {   // MySQL is off or the login is wrong
            IO.println("Connection issue " + e.getMessage());
        }

        return con;
    }

    // Only to test the connection
    void main() {
        DBConnection.dbConnect();
    }
}

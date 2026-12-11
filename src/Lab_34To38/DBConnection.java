package Lab_34To38;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() throws Exception {

        String url = "jdbc:mysql://localhost:3306/java_lab_db";
        String user = "lemon";
        String password = "change_"; // Enter your MySQL password here

        Class.forName("com.mysql.cj.jdbc.Driver");

        Connection con = DriverManager.getConnection(
            url, user, password
        );

        return con;
    }
}

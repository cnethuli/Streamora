package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String jdbcURL =  "jdbc:mysql://localhost:3306/streamora?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";;
    private static final String jdbcUsername = "root";
    private static final String jdbcPassword = "hehe";

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
    }
}

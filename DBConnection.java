import java.sql.*;

public class DBConnection {

    static final String URL =
    "jdbc:mysql://localhost:3306/quiz_system";

    static final String USER = "root";
static final String PASSWORD = "root";
    public static Connection getConnection() {

        try {

            // LOAD DRIVER
            Class.forName(
            "com.mysql.cj.jdbc.Driver");

            Connection con =
            DriverManager.getConnection(
            URL,
            USER,
            PASSWORD);

            return con;

        } catch(Exception e) {

            System.out.println(e);

            return null;
        }
    }
}
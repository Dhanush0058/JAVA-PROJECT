import java.sql.*;
import java.util.Scanner;

public class RegisterUser {

    public static void register() {

        Scanner sc = new Scanner(System.in);

        try {

            Connection con =
            DBConnection.getConnection();

            System.out.print("Enter Username: ");
            String username = sc.nextLine();

            System.out.print("Enter Password: ");
            String password = sc.nextLine();

            String query =
            "INSERT INTO users(username,password) VALUES(?,?)";

            PreparedStatement ps =
            con.prepareStatement(query);

            ps.setString(1, username);
            ps.setString(2, password);

            int rows = ps.executeUpdate();

            if(rows > 0) {
                System.out.println("Registration Successful!");
            }

            con.close();

        } catch(Exception e) {

            System.out.println(e);
        }
    }
}
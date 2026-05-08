import java.sql.*;
import java.util.Scanner;

public class LoginUser {

    public static String login() {

        Scanner sc = new Scanner(System.in);

        try {

            Connection con =
            DBConnection.getConnection();

            System.out.print("Enter Username: ");
            String username = sc.nextLine();

            System.out.print("Enter Password: ");
            String password = sc.nextLine();

            String query =
            "SELECT * FROM users WHERE username=? AND password=?";

            PreparedStatement ps =
            con.prepareStatement(query);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                System.out.println("Login Successful!");

                return username;
            }

            else {

                System.out.println("Invalid Credentials!");
            }

            con.close();

        } catch(Exception e) {

            System.out.println(e);
        }

        return null;
    }
}
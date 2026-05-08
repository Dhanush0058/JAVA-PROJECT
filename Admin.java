import java.sql.*;
import java.util.Scanner;

public class Admin {

    static Scanner sc = new Scanner(System.in);

    public static void adminLogin() {

        try {

            Connection con =
            DBConnection.getConnection();

            System.out.print("Admin Username: ");
            String username = sc.nextLine();

            System.out.print("Admin Password: ");
            String password = sc.nextLine();

            String query =
            "SELECT * FROM admin WHERE username=? AND password=?";

            PreparedStatement ps =
            con.prepareStatement(query);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs =
            ps.executeQuery();

            if(rs.next()) {

                System.out.println("Admin Login Successful!");

                adminMenu();
            }

            else {

                System.out.println("Invalid Admin Credentials!");
            }

            con.close();

        } catch(Exception e) {

            System.out.println(e);
        }
    }

    public static void adminMenu() {

        while(true) {

            System.out.println("\n===== ADMIN PANEL =====");

            System.out.println("1. Add Question");
            System.out.println("2. Delete Question");
            System.out.println("3. View Users");
            System.out.println("4. Logout");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {

                case 1:
                    addQuestion();
                    break;

                case 2:
                    deleteQuestion();
                    break;

                case 3:
                    viewUsers();
                    break;

                case 4:
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

    public static void addQuestion() {

        try {

            Connection con =
            DBConnection.getConnection();

            System.out.print("Enter Question: ");
            String question = sc.nextLine();

            System.out.print("Option 1: ");
            String op1 = sc.nextLine();

            System.out.print("Option 2: ");
            String op2 = sc.nextLine();

            System.out.print("Option 3: ");
            String op3 = sc.nextLine();

            System.out.print("Option 4: ");
            String op4 = sc.nextLine();

            System.out.print("Correct Answer (1-4): ");
            String correct = sc.nextLine();

            String query =
            "INSERT INTO questions(question, option1, option2, option3, option4, correct_answer) VALUES(?,?,?,?,?,?)";

            PreparedStatement ps =
            con.prepareStatement(query);

            ps.setString(1, question);
            ps.setString(2, op1);
            ps.setString(3, op2);
            ps.setString(4, op3);
            ps.setString(5, op4);
            ps.setString(6, correct);

            ps.executeUpdate();

            System.out.println("Question Added Successfully!");

            con.close();

        } catch(Exception e) {

            System.out.println(e);
        }
    }

    public static void deleteQuestion() {

        try {

            Connection con =
            DBConnection.getConnection();

            System.out.print("Enter Question ID to Delete: ");

            int qid = sc.nextInt();
            sc.nextLine();

            String query =
            "DELETE FROM questions WHERE qid=?";

            PreparedStatement ps =
            con.prepareStatement(query);

            ps.setInt(1, qid);

            int rows =
            ps.executeUpdate();

            if(rows > 0) {

                System.out.println("Question Deleted!");
            }

            else {

                System.out.println("Question Not Found!");
            }

            con.close();

        } catch(Exception e) {

            System.out.println(e);
        }
    }

    public static void viewUsers() {

        try {

            Connection con =
            DBConnection.getConnection();

            String query =
            "SELECT * FROM users";

            Statement st =
            con.createStatement();

            ResultSet rs =
            st.executeQuery(query);

            System.out.println("\n===== USERS =====");

            while(rs.next()) {

                System.out.println(
                rs.getInt("id")
                + " "
                + rs.getString("username"));
            }

            con.close();

        } catch(Exception e) {

            System.out.println(e);
        }
    }
}
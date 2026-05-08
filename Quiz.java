import java.sql.*;
import java.util.Scanner;

public class Quiz {

    public static void startQuiz(String username) {

        Scanner sc = new Scanner(System.in);

        int score = 0;

        try {

            Connection con =
            DBConnection.getConnection();

            String query =
            "SELECT * FROM questions ORDER BY RAND() LIMIT 5";

            Statement st =
            con.createStatement();

            ResultSet rs =
            st.executeQuery(query);

            while(rs.next()) {

                System.out.println("\nQuestion:");

                System.out.println(
                rs.getString("question"));

                System.out.println(
                "1. " + rs.getString("option1"));

                System.out.println(
                "2. " + rs.getString("option2"));

                System.out.println(
                "3. " + rs.getString("option3"));

                System.out.println(
                "4. " + rs.getString("option4"));

                System.out.print("Enter Answer: ");

                String answer =
                sc.nextLine();

                if(answer.equals(
                rs.getString("correct_answer"))) {

                    System.out.println("Correct!");

                    score++;
                }

                else {

                    System.out.println("Wrong!");
                }
            }

            System.out.println(
            "\nFinal Score: " + score);

            saveScore(username, score);

            con.close();

        } catch(Exception e) {

            System.out.println(e);
        }
    }

    public static void saveScore(
    String username,
    int score) {

        try {

            Connection con =
            DBConnection.getConnection();

            String query =
            "INSERT INTO scores(username,score) VALUES(?,?)";

            PreparedStatement ps =
            con.prepareStatement(query);

            ps.setString(1, username);

            ps.setInt(2, score);

            ps.executeUpdate();

            con.close();

        } catch(Exception e) {

            System.out.println(e);
        }
    }
}
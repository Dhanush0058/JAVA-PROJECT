import java.sql.*;

public class Leaderboard {

    public static void showLeaderboard() {

        try {

            Connection con =
            DBConnection.getConnection();

            String query =
            "SELECT * FROM scores ORDER BY score DESC";

            Statement st =
            con.createStatement();

            ResultSet rs =
            st.executeQuery(query);

            System.out.println("\n===== LEADERBOARD =====");

            int rank = 1;

            while(rs.next()) {

                System.out.println(
                rank + ". "
                + rs.getString("username")
                + " : "
                + rs.getInt("score"));

                rank++;
            }

            con.close();

        } catch(Exception e) {

            System.out.println(e);
        }
    }
}
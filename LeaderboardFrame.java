import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.sql.*;

public class LeaderboardFrame extends JFrame {

    JTable table;

    DefaultTableModel model;

    LeaderboardFrame() {

        setTitle("Leaderboard");

        setSize(550,420);

        setLayout(null);

        getContentPane().setBackground(
        new Color(20,20,20));

        JLabel title =
        new JLabel("Leaderboard");

        title.setBounds(190,20,200,40);

        title.setForeground(Color.WHITE);

        title.setFont(
        new Font("Arial", Font.BOLD, 26));

        add(title);

        model = new DefaultTableModel();

        model.addColumn("Rank");

        model.addColumn("Username");

        model.addColumn("Score");

        table = new JTable(model);

        table.setRowHeight(35);

        table.setFont(
        new Font("Arial", Font.PLAIN, 16));

        table.setBackground(
        new Color(40,40,40));

        table.setForeground(Color.WHITE);

        table.setGridColor(Color.GRAY);

        table.setSelectionBackground(
        new Color(70,130,180));

        JTableHeader header =
        table.getTableHeader();

        header.setBackground(
        new Color(60,60,60));

        header.setForeground(Color.WHITE);

        header.setFont(
        new Font("Arial", Font.BOLD, 16));

        JScrollPane sp =
        new JScrollPane(table);

        sp.setBounds(40,80,450,250);

        add(sp);

        loadLeaderboard();

        setVisible(true);
    }

    void loadLeaderboard() {

        try {

            Connection con =
            DBConnection.getConnection();

            String query =
            "SELECT * FROM scores ORDER BY score DESC";

            Statement st =
            con.createStatement();

            ResultSet rs =
            st.executeQuery(query);

            int rank = 1;

            while(rs.next()) {

                model.addRow(new Object[] {

                    rank,

                    rs.getString("username"),

                    rs.getInt("score")
                });

                rank++;
            }

            con.close();

        } catch(Exception e) {

            System.out.println(e);
        }
    }
}
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.sql.*;

public class ViewScoresFrame extends JFrame {

    JTable table;

    DefaultTableModel model;

    ViewScoresFrame() {

        setTitle("View Scores");

        setSize(500,400);

        setLayout(null);

        getContentPane().setBackground(
        new Color(20,20,20));

        model = new DefaultTableModel();

        model.addColumn("Username");

        model.addColumn("Score");

        table = new JTable(model);

        JScrollPane sp =
        new JScrollPane(table);

        sp.setBounds(40,40,400,250);

        add(sp);

        loadScores();

        setVisible(true);
    }

    void loadScores() {

        try {

            Connection con =
            DBConnection.getConnection();

            Statement st =
            con.createStatement();

            ResultSet rs =
            st.executeQuery(
            "SELECT * FROM scores ORDER BY score DESC");

            while(rs.next()) {

                model.addRow(new Object[] {

                    rs.getString("username"),

                    rs.getInt("score")
                });
            }

            con.close();

        } catch(Exception e) {

            System.out.println(e);
        }
    }
}
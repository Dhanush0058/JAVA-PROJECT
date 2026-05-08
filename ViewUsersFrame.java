import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.sql.*;

public class ViewUsersFrame extends JFrame {

    JTable table;

    DefaultTableModel model;

    ViewUsersFrame() {

        setTitle("View Users");

        setSize(500,400);

        setLayout(null);

        getContentPane().setBackground(
        new Color(20,20,20));

        model = new DefaultTableModel();

        model.addColumn("ID");

        model.addColumn("Username");

        table = new JTable(model);

        JScrollPane sp =
        new JScrollPane(table);

        sp.setBounds(40,40,400,250);

        add(sp);

        loadUsers();

        setVisible(true);
    }

    void loadUsers() {

        try {

            Connection con =
            DBConnection.getConnection();

            Statement st =
            con.createStatement();

            ResultSet rs =
            st.executeQuery(
            "SELECT * FROM users");

            while(rs.next()) {

                model.addRow(new Object[] {

                    rs.getInt("id"),

                    rs.getString("username")
                });
            }

            con.close();

        } catch(Exception e) {

            System.out.println(e);
        }
    }
}
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class AdminLoginFrame extends JFrame
implements ActionListener {

    JLabel l1, l2;

    JTextField tf1;

    JPasswordField pf1;

    JButton loginButton;

    AdminLoginFrame() {

        setTitle("Admin Login");

        setSize(400,300);

        setLayout(null);

        getContentPane().setBackground(
        new Color(30,30,30));

        l1 = new JLabel("Admin Username");

        l1.setBounds(40,50,150,30);

        l1.setForeground(Color.WHITE);

        l1.setFont(
        new Font("Arial", Font.BOLD, 16));

        add(l1);

        tf1 = new JTextField();

        tf1.setBounds(190,50,140,30);

        tf1.setBackground(
        new Color(50,50,50));

        tf1.setForeground(Color.WHITE);

        add(tf1);

        l2 = new JLabel("Password");

        l2.setBounds(40,110,150,30);

        l2.setForeground(Color.WHITE);

        l2.setFont(
        new Font("Arial", Font.BOLD, 16));

        add(l2);

        pf1 = new JPasswordField();

        pf1.setBounds(190,110,140,30);

        pf1.setBackground(
        new Color(50,50,50));

        pf1.setForeground(Color.WHITE);

        add(pf1);

        loginButton = new JButton("Login");

        loginButton.setBounds(120,190,120,40);

        loginButton.setBackground(
        new Color(70,130,180));

        loginButton.setForeground(Color.WHITE);

        loginButton.setFocusPainted(false);

        loginButton.addActionListener(this);

        add(loginButton);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        String username = tf1.getText();

        String password =
        String.valueOf(pf1.getPassword());

        try {

            Connection con =
            DBConnection.getConnection();

            String query =
            "SELECT * FROM admin WHERE username=? AND password=?";

            PreparedStatement ps =
            con.prepareStatement(query);

            ps.setString(1, username);

            ps.setString(2, password);

            ResultSet rs =
            ps.executeQuery();

            if(rs.next()) {

                JOptionPane.showMessageDialog(
                this,
                "Admin Login Successful!");

                new AdminDashboardFrame();

                dispose();
            }

            else {

                JOptionPane.showMessageDialog(
                this,
                "Invalid Admin Credentials!");
            }

            con.close();

        } catch(Exception ex) {

            System.out.println(ex);
        }
    }
}
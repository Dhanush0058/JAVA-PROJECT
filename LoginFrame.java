import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class LoginFrame extends JFrame
implements ActionListener {

    JLabel l1, l2;

    JTextField tf1;

    JPasswordField pf1;

    JButton b1, b2, b3;

    LoginFrame() {

        setTitle("Quiz System Login");

        setSize(400,350);

        setLayout(null);

        setDefaultCloseOperation(
        JFrame.EXIT_ON_CLOSE);

        getContentPane().setBackground(
        new Color(30,30,30));

        l1 = new JLabel("Username");

        l1.setBounds(50,50,100,30);

        l1.setForeground(Color.WHITE);

        l1.setFont(
        new Font("Arial", Font.BOLD, 16));

        add(l1);

        tf1 = new JTextField();

        tf1.setBounds(150,50,150,30);

        tf1.setBackground(
        new Color(50,50,50));

        tf1.setForeground(Color.WHITE);

        add(tf1);

        l2 = new JLabel("Password");

        l2.setBounds(50,100,100,30);

        l2.setForeground(Color.WHITE);

        l2.setFont(
        new Font("Arial", Font.BOLD, 16));

        add(l2);

        pf1 = new JPasswordField();

        pf1.setBounds(150,100,150,30);

        pf1.setBackground(
        new Color(50,50,50));

        pf1.setForeground(Color.WHITE);

        add(pf1);

        b1 = new JButton("Login");

        b1.setBounds(40,180,100,40);

        b1.setBackground(
        new Color(70,130,180));

        b1.setForeground(Color.WHITE);

        b1.setFocusPainted(false);

        b1.addActionListener(this);

        add(b1);

        b2 = new JButton("Register");

        b2.setBounds(150,180,120,40);

        b2.setBackground(
        new Color(60,179,113));

        b2.setForeground(Color.WHITE);

        b2.setFocusPainted(false);

        b2.addActionListener(this);

        add(b2);

        b3 = new JButton("Admin");

        b3.setBounds(120,250,120,40);

        b3.setBackground(
        new Color(220,20,60));

        b3.setForeground(Color.WHITE);

        b3.setFocusPainted(false);

        b3.addActionListener(this);

        add(b3);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if(e.getSource() == b1) {

            loginUser();
        }

        if(e.getSource() == b2) {

            new RegisterFrame();
        }

        if(e.getSource() == b3) {

            new AdminLoginFrame();
        }
    }

    void loginUser() {

        String username = tf1.getText();

        String password =
        String.valueOf(pf1.getPassword());

        try {

            Connection con =
            DBConnection.getConnection();

            String query =
            "SELECT * FROM users WHERE username=? AND password=?";

            PreparedStatement ps =
            con.prepareStatement(query);

            ps.setString(1, username);

            ps.setString(2, password);

            ResultSet rs =
            ps.executeQuery();

            if(rs.next()) {

                JOptionPane.showMessageDialog(
                this,
                "Login Successful!");

                new DashboardFrame(username);

                dispose();
            }

            else {

                JOptionPane.showMessageDialog(
                this,
                "Invalid Credentials!");
            }

            con.close();

        } catch(Exception ex) {

            System.out.println(ex);
        }
    }
}
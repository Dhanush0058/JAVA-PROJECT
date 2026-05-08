import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class RegisterFrame extends JFrame
implements ActionListener {

    JLabel l1, l2;

    JTextField tf1;

    JPasswordField pf1;

    JButton b1;

    RegisterFrame() {

        setTitle("Register");

        setSize(400,300);

        setLayout(null);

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

        l2.setBounds(50,110,100,30);

        l2.setForeground(Color.WHITE);

        l2.setFont(
        new Font("Arial", Font.BOLD, 16));

        add(l2);

        pf1 = new JPasswordField();

        pf1.setBounds(150,110,150,30);

        pf1.setBackground(
        new Color(50,50,50));

        pf1.setForeground(Color.WHITE);

        add(pf1);

        b1 = new JButton("Register");

        b1.setBounds(120,190,120,40);

        b1.setBackground(
        new Color(60,179,113));

        b1.setForeground(Color.WHITE);

        b1.setFocusPainted(false);

        b1.addActionListener(this);

        add(b1);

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
            "INSERT INTO users(username,password) VALUES(?,?)";

            PreparedStatement ps =
            con.prepareStatement(query);

            ps.setString(1, username);

            ps.setString(2, password);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
            this,
            "Registration Successful!");

            dispose();

            con.close();

        } catch(Exception ex) {

            System.out.println(ex);
        }
    }
}
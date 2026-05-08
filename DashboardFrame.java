import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DashboardFrame extends JFrame
implements ActionListener {

    JButton b1, b2, b3;

    String username;

    DashboardFrame(String username) {

        this.username = username;

        setTitle("Dashboard");

        setSize(450,350);

        setLayout(null);

        getContentPane().setBackground(
        new Color(25,25,25));

        JLabel l1 =
        new JLabel("Welcome " + username);

        l1.setBounds(110,40,250,40);

        l1.setForeground(Color.WHITE);

        l1.setFont(
        new Font("Arial", Font.BOLD, 22));

        add(l1);

        b1 = new JButton("Start Quiz");

        b1.setBounds(120,100,180,45);

        b1.setBackground(
        new Color(70,130,180));

        b1.setForeground(Color.WHITE);

        b1.setFocusPainted(false);

        add(b1);

        b2 = new JButton("Leaderboard");

        b2.setBounds(120,170,180,45);

        b2.setBackground(
        new Color(138,43,226));

        b2.setForeground(Color.WHITE);

        b2.setFocusPainted(false);

        add(b2);

        b3 = new JButton("Logout");

        b3.setBounds(120,240,180,45);

        b3.setBackground(
        new Color(220,20,60));

        b3.setForeground(Color.WHITE);

        b3.setFocusPainted(false);

        add(b3);

        b1.addActionListener(this);

        b2.addActionListener(this);

        b3.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if(e.getSource() == b1) {

            new QuizFrame(username);

            dispose();
        }

        if(e.getSource() == b2) {

            new LeaderboardFrame();
        }

        if(e.getSource() == b3) {

            dispose();

            new LoginFrame();
        }
    }
}
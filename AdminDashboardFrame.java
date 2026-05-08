import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AdminDashboardFrame extends JFrame
implements ActionListener {

    JButton b1, b2, b3, b4, b5;

    AdminDashboardFrame() {

        setTitle("Admin Dashboard");

        setSize(500,450);

        setLayout(null);

        getContentPane().setBackground(
        new Color(20,20,20));

        JLabel title =
        new JLabel("Admin Panel");

        title.setBounds(160,30,250,40);

        title.setForeground(Color.WHITE);

        title.setFont(
        new Font("Arial", Font.BOLD, 28));

        add(title);

        b1 = new JButton("Add Question");

        b1.setBounds(140,100,200,40);

        styleButton(b1);

        add(b1);

        b2 = new JButton("Delete Question");

        b2.setBounds(140,160,200,40);

        styleButton(b2);

        add(b2);

        b3 = new JButton("View Users");

        b3.setBounds(140,220,200,40);

        styleButton(b3);

        add(b3);

        b4 = new JButton("View Scores");

        b4.setBounds(140,280,200,40);

        styleButton(b4);

        add(b4);

        b5 = new JButton("Logout");

        b5.setBounds(140,340,200,40);

        b5.setBackground(
        new Color(220,20,60));

        b5.setForeground(Color.WHITE);

        b5.setFocusPainted(false);

        add(b5);

        b1.addActionListener(this);

        b2.addActionListener(this);

        b3.addActionListener(this);

        b4.addActionListener(this);

        b5.addActionListener(this);

        setVisible(true);
    }

    void styleButton(JButton btn) {

        btn.setBackground(
        new Color(70,130,180));

        btn.setForeground(Color.WHITE);

        btn.setFocusPainted(false);

        btn.setFont(
        new Font("Arial", Font.BOLD, 15));
    }

    public void actionPerformed(ActionEvent e) {

        if(e.getSource() == b1) {

            new AddQuestionFrame();
        }

        if(e.getSource() == b2) {

            new DeleteQuestionFrame();
        }

        if(e.getSource() == b3) {

            new ViewUsersFrame();
        }

        if(e.getSource() == b4) {

            new ViewScoresFrame();
        }

        if(e.getSource() == b5) {

            dispose();

            new LoginFrame();
        }
    }
}
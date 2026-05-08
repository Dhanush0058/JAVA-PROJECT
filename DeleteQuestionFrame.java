import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class DeleteQuestionFrame extends JFrame
implements ActionListener {

    JTextField qidField;

    JButton deleteButton;

    DeleteQuestionFrame() {

        setTitle("Delete Question");

        setSize(400,250);

        setLayout(null);

        getContentPane().setBackground(
        new Color(20,20,20));

        JLabel l1 =
        new JLabel("Question ID");

        l1.setBounds(40,60,120,30);

        l1.setForeground(Color.WHITE);

        add(l1);

        qidField = new JTextField();

        qidField.setBounds(170,60,150,30);

        qidField.setBackground(
        new Color(50,50,50));

        qidField.setForeground(Color.WHITE);

        add(qidField);

        deleteButton =
        new JButton("Delete");

        deleteButton.setBounds(120,140,120,40);

        deleteButton.setBackground(
        new Color(220,20,60));

        deleteButton.setForeground(Color.WHITE);

        deleteButton.addActionListener(this);

        add(deleteButton);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        try {

            Connection con =
            DBConnection.getConnection();

            String query =
            "DELETE FROM questions WHERE qid=?";

            PreparedStatement ps =
            con.prepareStatement(query);

            ps.setInt(
            1,
            Integer.parseInt(
            qidField.getText()));

            int rows =
            ps.executeUpdate();

            if(rows > 0) {

                JOptionPane.showMessageDialog(
                this,
                "Question Deleted!");
            }

            else {

                JOptionPane.showMessageDialog(
                this,
                "Question Not Found!");
            }

            con.close();

        } catch(Exception ex) {

            System.out.println(ex);
        }
    }
}

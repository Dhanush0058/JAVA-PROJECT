import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class AddQuestionFrame extends JFrame
implements ActionListener {

    JTextField qtf, o1, o2, o3, o4, ans;

    JButton addButton;

    AddQuestionFrame() {

        setTitle("Add Question");

        setSize(600,500);

        setLayout(null);

        getContentPane().setBackground(
        new Color(20,20,20));

        JLabel title =
        new JLabel("Add Question");

        title.setBounds(180,20,250,40);

        title.setForeground(Color.WHITE);

        title.setFont(
        new Font("Arial", Font.BOLD, 24));

        add(title);

        qtf = createField("Question",50);

        o1 = createField("Option 1",110);

        o2 = createField("Option 2",170);

        o3 = createField("Option 3",230);

        o4 = createField("Option 4",290);

        ans = createField("Correct Answer",350);

        addButton = new JButton("Add");

        addButton.setBounds(220,410,120,40);

        addButton.setBackground(
        new Color(70,130,180));

        addButton.setForeground(Color.WHITE);

        addButton.addActionListener(this);

        add(addButton);

        setVisible(true);
    }

    JTextField createField(String label, int y) {

        JLabel l = new JLabel(label);

        l.setBounds(50,y,150,30);

        l.setForeground(Color.WHITE);

        add(l);

        JTextField tf = new JTextField();

        tf.setBounds(220,y,300,30);

        tf.setBackground(
        new Color(50,50,50));

        tf.setForeground(Color.WHITE);

        add(tf);

        return tf;
    }

    public void actionPerformed(ActionEvent e) {

        try {

            Connection con =
            DBConnection.getConnection();

            String query =
            "INSERT INTO questions(question, option1, option2, option3, option4, correct_answer) VALUES(?,?,?,?,?,?)";

            PreparedStatement ps =
            con.prepareStatement(query);

            ps.setString(1, qtf.getText());

            ps.setString(2, o1.getText());

            ps.setString(3, o2.getText());

            ps.setString(4, o3.getText());

            ps.setString(5, o4.getText());

            ps.setString(6, ans.getText());

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
            this,
            "Question Added!");

            con.close();

        } catch(Exception ex) {

            System.out.println(ex);
        }
    }
}
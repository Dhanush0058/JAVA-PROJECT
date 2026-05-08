import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class QuizFrame extends JFrame
implements ActionListener {

    JLabel questionLabel;

    JLabel timerLabel;

    JRadioButton op1, op2, op3, op4;

    ButtonGroup bg;

    JButton nextButton;

    JProgressBar progressBar;

    Timer timer;

    int timeLeft = 10;

    int score = 0;

    int currentQuestion = 0;

    int correctOption;

    String username;

    ResultSet rs;

    Connection con;

    Statement st;

    QuizFrame(String username) {

        this.username = username;

        setTitle("Quiz");

        setSize(650,500);

        setLayout(null);

        getContentPane().setBackground(
        new Color(20,20,20));

        questionLabel = new JLabel();

        questionLabel.setBounds(40,30,500,40);

        questionLabel.setForeground(Color.WHITE);

        questionLabel.setFont(
        new Font("Arial", Font.BOLD, 18));

        add(questionLabel);

        timerLabel = new JLabel("Time Left: 10");

        timerLabel.setBounds(500,30,120,30);

        timerLabel.setForeground(Color.YELLOW);

        timerLabel.setFont(
        new Font("Arial", Font.BOLD, 16));

        add(timerLabel);

        op1 = new JRadioButton();

        op1.setBounds(50,100,500,30);

        styleRadioButton(op1);

        add(op1);

        op2 = new JRadioButton();

        op2.setBounds(50,150,500,30);

        styleRadioButton(op2);

        add(op2);

        op3 = new JRadioButton();

        op3.setBounds(50,200,500,30);

        styleRadioButton(op3);

        add(op3);

        op4 = new JRadioButton();

        op4.setBounds(50,250,500,30);

        styleRadioButton(op4);

        add(op4);

        bg = new ButtonGroup();

        bg.add(op1);

        bg.add(op2);

        bg.add(op3);

        bg.add(op4);

        nextButton = new JButton("Next");

        nextButton.setBounds(240,320,140,45);

        nextButton.setBackground(
        new Color(70,130,180));

        nextButton.setForeground(Color.WHITE);

        nextButton.setFocusPainted(false);

        nextButton.setFont(
        new Font("Arial", Font.BOLD, 16));

        nextButton.addActionListener(this);

        add(nextButton);

        progressBar = new JProgressBar();

        progressBar.setBounds(50,400,520,25);

        progressBar.setMinimum(0);

        progressBar.setMaximum(5);

        progressBar.setValue(0);

        progressBar.setStringPainted(true);

        progressBar.setBackground(
        new Color(40,40,40));

        progressBar.setForeground(
        new Color(70,130,180));

        add(progressBar);

        loadQuestion();

        setVisible(true);
    }

    void styleRadioButton(JRadioButton rb) {

        rb.setBackground(new Color(20,20,20));

        rb.setForeground(Color.WHITE);

        rb.setFont(
        new Font("Arial", Font.PLAIN, 16));
    }

    void loadQuestion() {

        try {

            if(con == null) {

                con =
                DBConnection.getConnection();

                st =
                con.createStatement();

                rs =
                st.executeQuery(
                "SELECT * FROM questions ORDER BY RAND() LIMIT 5");
            }

            if(rs.next()) {

                currentQuestion++;

                progressBar.setValue(currentQuestion);

                questionLabel.setText(
                currentQuestion + ". "
                + rs.getString("question"));

                op1.setText(
                rs.getString("option1"));

                op2.setText(
                rs.getString("option2"));

                op3.setText(
                rs.getString("option3"));

                op4.setText(
                rs.getString("option4"));

                correctOption =
                Integer.parseInt(
                rs.getString("correct_answer"));

                bg.clearSelection();

                startTimer();
            }

            else {

                saveScore();

                JOptionPane.showMessageDialog(
                this,
                "🎉 Quiz Finished!\n\nYour Score: "
                + score + "/5");

                dispose();

                new DashboardFrame(username);
            }

        } catch(Exception e) {

            System.out.println(e);
        }
    }

    void startTimer() {

        timeLeft = 10;

        timerLabel.setText(
        "Time Left: " + timeLeft);

        if(timer != null) {

            timer.stop();
        }

        timer = new Timer(1000,
        new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                timeLeft--;

                timerLabel.setText(
                "Time Left: " + timeLeft);

                if(timeLeft <= 0) {

                    timer.stop();

                    JOptionPane.showMessageDialog(
                    null,
                    "⏰ Time Up!");

                    loadQuestion();
                }
            }
        });

        timer.start();
    }

    public void actionPerformed(ActionEvent e) {

        int selected = 0;

        if(op1.isSelected()) selected = 1;

        if(op2.isSelected()) selected = 2;

        if(op3.isSelected()) selected = 3;

        if(op4.isSelected()) selected = 4;

        if(selected == correctOption) {

            score++;

            JOptionPane.showMessageDialog(
            this,
            "✅ Correct Answer!");
        }

        else {

            JOptionPane.showMessageDialog(
            this,
            "❌ Wrong Answer!");
        }

        timer.stop();

        loadQuestion();
    }

    void saveScore() {

        try {

            Connection con =
            DBConnection.getConnection();

            String query =
            "INSERT INTO scores(username,score) VALUES(?,?)";

            PreparedStatement ps =
            con.prepareStatement(query);

            ps.setString(1, username);

            ps.setInt(2, score);

            ps.executeUpdate();

            con.close();

        } catch(Exception e) {

            System.out.println(e);
        }
    }
}
package quiz.application;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class AddQuestion extends JFrame implements ActionListener {

    JTextField tfQuestion, tfOption1, tfOption2, tfOption3, tfOption4, tfAnswer;
    JButton btnSave, btnBack;
    int quizId;

    public AddQuestion(int quizId) {
        this.quizId = quizId;

        setTitle("Add Question");
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        JLabel heading = new JLabel("Add Question");
        heading.setBounds(120, 10, 300, 30);
        heading.setFont(new Font("Verdana", Font.BOLD, 22));
        heading.setForeground(new Color(30, 144, 254));
        add(heading);

        JLabel lblQuestion = new JLabel("Question:");
        lblQuestion.setBounds(50, 70, 100, 25);
        add(lblQuestion);
        tfQuestion = new JTextField();
        tfQuestion.setBounds(150, 70, 250, 25);
        add(tfQuestion);

        JLabel lblOpt1 = new JLabel("Option 1:");
        lblOpt1.setBounds(50, 110, 100, 25);
        add(lblOpt1);
        tfOption1 = new JTextField();
        tfOption1.setBounds(150, 110, 250, 25);
        add(tfOption1);

        JLabel lblOpt2 = new JLabel("Option 2:");
        lblOpt2.setBounds(50, 150, 100, 25);
        add(lblOpt2);
        tfOption2 = new JTextField();
        tfOption2.setBounds(150, 150, 250, 25);
        add(tfOption2);

        JLabel lblOpt3 = new JLabel("Option 3:");
        lblOpt3.setBounds(50, 190, 100, 25);
        add(lblOpt3);
        tfOption3 = new JTextField();
        tfOption3.setBounds(150, 190, 250, 25);
        add(tfOption3);

        JLabel lblOpt4 = new JLabel("Option 4:");
        lblOpt4.setBounds(50, 230, 100, 25);
        add(lblOpt4);
        tfOption4 = new JTextField();
        tfOption4.setBounds(150, 230, 250, 25);
        add(tfOption4);

        JLabel lblAnswer = new JLabel("Answer:");
        lblAnswer.setBounds(50, 270, 100, 25);
        add(lblAnswer);
        tfAnswer = new JTextField();
        tfAnswer.setBounds(150, 270, 250, 25);
        add(tfAnswer);

        btnSave = new JButton("Save Question");
        btnSave.setBounds(100, 320, 150, 30);
        btnSave.setBackground(new Color(34, 139, 34));
        btnSave.setForeground(Color.WHITE);
        btnSave.addActionListener(this);
        add(btnSave);

        btnBack = new JButton("Back");
        btnBack.setBounds(270, 320, 100, 30);
        btnBack.setBackground(new Color(128, 0, 0));
        btnBack.setForeground(Color.WHITE);
        btnBack.addActionListener(this);
        add(btnBack);

        setSize(450, 420);
        setLocation(600, 300);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == btnSave) {
            String question = tfQuestion.getText().trim();
            String opt1 = tfOption1.getText().trim();
            String opt2 = tfOption2.getText().trim();
            String opt3 = tfOption3.getText().trim();
            String opt4 = tfOption4.getText().trim();
            String answer = tfAnswer.getText().trim();

            if (question.isEmpty() || opt1.isEmpty() || opt2.isEmpty() || opt3.isEmpty() || opt4.isEmpty() || answer.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields!");
                return;
            }

            try {
                Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/quiz_app", "root", "Sanika@29");
                PreparedStatement ps = con.prepareStatement("INSERT INTO questions (quiz_id, question, option1, option2, option3, option4, answer) VALUES (?, ?, ?, ?, ?, ?, ?)");
                ps.setInt(1, quizId);
                ps.setString(2, question);
                ps.setString(3, opt1);
                ps.setString(4, opt2);
                ps.setString(5, opt3);
                ps.setString(6, opt4);
                ps.setString(7, answer);
                ps.executeUpdate();

                JOptionPane.showMessageDialog(this, "Question Added Successfully!");
                con.close();

                tfQuestion.setText("");
                tfOption1.setText("");
                tfOption2.setText("");
                tfOption3.setText("");
                tfOption4.setText("");
                tfAnswer.setText("");

            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            }

        } else if (ae.getSource() == btnBack) {
            setVisible(false);
            new CreateQuiz();
        }
    }
}


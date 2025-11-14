package quiz.application;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class CreateQuiz extends JFrame implements ActionListener {

    JTextField tfQuizTitle, tfCategory;
    JButton btnCreateQuiz, btnAddQuestion, btnBack;

    public CreateQuiz() {
        setTitle("Create Quiz");
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        JLabel heading = new JLabel("Create a New Quiz");
        heading.setBounds(120, 20, 300, 40);
        heading.setFont(new Font("Verdana", Font.BOLD, 22));
        heading.setForeground(new Color(30, 144, 254));
        add(heading);

        JLabel lblQuizTitle = new JLabel("Quiz Title:");
        lblQuizTitle.setBounds(50, 100, 120, 25);
        lblQuizTitle.setFont(new Font("Tahoma", Font.BOLD, 16));
        add(lblQuizTitle);

        tfQuizTitle = new JTextField();
        tfQuizTitle.setBounds(180, 100, 200, 25);
        add(tfQuizTitle);

        JLabel lblCategory = new JLabel("Category:");
        lblCategory.setBounds(50, 150, 120, 25);
        lblCategory.setFont(new Font("Tahoma", Font.BOLD, 16));
        add(lblCategory);

        tfCategory = new JTextField();
        tfCategory.setBounds(180, 150, 200, 25);
        add(tfCategory);

        btnCreateQuiz = new JButton("Create Quiz");
        btnCreateQuiz.setBounds(80, 230, 130, 30);
        btnCreateQuiz.setBackground(new Color(30, 144, 254));
        btnCreateQuiz.setForeground(Color.WHITE);
        btnCreateQuiz.addActionListener(this);
        add(btnCreateQuiz);

        btnAddQuestion = new JButton("Add Question");
        btnAddQuestion.setBounds(230, 230, 150, 30);
        btnAddQuestion.setBackground(new Color(34, 139, 34));
        btnAddQuestion.setForeground(Color.WHITE);
        btnAddQuestion.setEnabled(false);
        btnAddQuestion.addActionListener(this);
        add(btnAddQuestion);

        btnBack = new JButton("Back");
        btnBack.setBounds(180, 290, 100, 30);
        btnBack.setBackground(new Color(128, 0, 0));
        btnBack.setForeground(Color.WHITE);
        btnBack.addActionListener(this);
        add(btnBack);

        setSize(450, 400);
        setLocation(600, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == btnCreateQuiz) {
            String quizTitle = tfQuizTitle.getText().trim();
            String category = tfCategory.getText().trim();

            if (quizTitle.isEmpty() || category.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in all fields!");
                return;
            }

            try {
                Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/quiz_app", "root", "Sanika@29");
                PreparedStatement ps = con.prepareStatement("INSERT INTO quizzes (title, category) VALUES (?, ?)", Statement.RETURN_GENERATED_KEYS);
                ps.setString(1, quizTitle);
                ps.setString(2, category);
                ps.executeUpdate();

                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) {
                    int quizId = rs.getInt(1);
                    JOptionPane.showMessageDialog(this, "Quiz Created Successfully!");
                    btnAddQuestion.setEnabled(true);
                    btnCreateQuiz.setEnabled(false);

                    // Store quizId to use when adding questions
                    btnAddQuestion.putClientProperty("quizId", quizId);
                }

                con.close();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Database Error: " + e.getMessage());
            }

        } else if (ae.getSource() == btnAddQuestion) {
            int quizId = (int) btnAddQuestion.getClientProperty("quizId");
            setVisible(false);
            new AddQuestion(quizId);
        } else if (ae.getSource() == btnBack) {
            setVisible(false);
            new Login(); // back to login
        }
    }

    public static void main(String[] args) {
        new CreateQuiz();
    }
}


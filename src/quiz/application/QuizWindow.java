package quiz.application;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class QuizWindow extends JFrame implements ActionListener {

    private int quizId;
    private int currentQuestionIndex = 0;
    private int score = 0;

    private List<Question> questions = new ArrayList<>();
    private JLabel questionLabel, titleLabel;
    private JRadioButton opt1, opt2, opt3, opt4;
    private ButtonGroup optionsGroup;
    private JButton nextButton, submitButton;

    public QuizWindow(int quizId) {
        this.quizId = quizId;

        setTitle("Quiz Window");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 500);
        setLocationRelativeTo(null);
        setLayout(null);

        // Title
        titleLabel = new JLabel("Quiz ID: " + quizId);
        titleLabel.setFont(new Font("Tahoma", Font.BOLD, 22));
        titleLabel.setBounds(250, 30, 400, 30);
        add(titleLabel);

        // Question
        questionLabel = new JLabel("Loading questions...");
        questionLabel.setFont(new Font("Tahoma", Font.PLAIN, 18));
        questionLabel.setBounds(50, 100, 600, 30);
        add(questionLabel);

        // Options
        opt1 = new JRadioButton();
        opt2 = new JRadioButton();
        opt3 = new JRadioButton();
        opt4 = new JRadioButton();

        opt1.setBounds(70, 150, 500, 25);
        opt2.setBounds(70, 180, 500, 25);
        opt3.setBounds(70, 210, 500, 25);
        opt4.setBounds(70, 240, 500, 25);

        optionsGroup = new ButtonGroup();
        optionsGroup.add(opt1);
        optionsGroup.add(opt2);
        optionsGroup.add(opt3);
        optionsGroup.add(opt4);

        add(opt1);
        add(opt2);
        add(opt3);
        add(opt4);

        // Buttons
        nextButton = new JButton("Next");
        nextButton.setBounds(200, 320, 100, 30);
        nextButton.addActionListener(this);
        add(nextButton);

        submitButton = new JButton("Submit");
        submitButton.setBounds(350, 320, 100, 30);
        submitButton.addActionListener(this);
        add(submitButton);

        loadQuestions();
        showQuestion(currentQuestionIndex);

        setVisible(true);
    }

    // ✅ Load questions from database
    private void loadQuestions() {
        try {
            Conn c = new Conn();
            String query = "SELECT * FROM questions WHERE quiz_id = ?";
            PreparedStatement pst = c.c.prepareStatement(query);
            pst.setInt(1, quizId);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                questions.add(new Question(
                        rs.getString("question"),
                        rs.getString("option1"),
                        rs.getString("option2"),
                        rs.getString("option3"),
                        rs.getString("option4"),
                        rs.getString("answer")
                ));
            }

            if (questions.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No questions found for this quiz!");
                setVisible(false);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✅ Show one question at a time
    private void showQuestion(int index) {
        if (index < questions.size()) {
            Question q = questions.get(index);
            questionLabel.setText("Q" + (index + 1) + ": " + q.question);
            opt1.setText(q.opt1);
            opt2.setText(q.opt2);
            opt3.setText(q.opt3);
            opt4.setText(q.opt4);
            optionsGroup.clearSelection();

            // If it's the last question, change button text
            if (index == questions.size() - 1) {
                nextButton.setEnabled(false);
            }
        } else {
            showScore();
        }
    }

    // ✅ Check answer
    private void checkAnswer() {
        Question currentQ = questions.get(currentQuestionIndex);
        String selected = null;

        if (opt1.isSelected()) selected = opt1.getText();
        else if (opt2.isSelected()) selected = opt2.getText();
        else if (opt3.isSelected()) selected = opt3.getText();
        else if (opt4.isSelected()) selected = opt4.getText();

        if (selected != null && selected.equals(currentQ.correctAnswer)) {
            score++;
        }
    }

    // ✅ When "Next" or "Submit" clicked
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == nextButton) {
            checkAnswer();
            currentQuestionIndex++;
            showQuestion(currentQuestionIndex);
        } else if (e.getSource() == submitButton) {
            checkAnswer();
            showScore();
        }
    }

    // ✅ Display final score
    private void showScore() {
        JOptionPane.showMessageDialog(this, "Quiz completed!\nYour Score: " + score + "/" + questions.size());
        setVisible(false);
    }

    // ✅ Helper class to hold question data
    class Question {
        String question, opt1, opt2, opt3, opt4, correctAnswer;

        Question(String question, String opt1, String opt2, String opt3, String opt4, String correctAnswer) {
            this.question = question;
            this.opt1 = opt1;
            this.opt2 = opt2;
            this.opt3 = opt3;
            this.opt4 = opt4;
            this.correctAnswer = correctAnswer;
        }
    }

    public static void main(String[] args) {
        new QuizWindow(1);
    }
}

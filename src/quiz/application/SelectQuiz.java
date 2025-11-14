package quiz.application;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.ArrayList;

public class SelectQuiz extends JFrame implements ActionListener {

    JComboBox<String> quizList;
    JButton startBtn, backBtn;
    ArrayList<Integer> quizIds = new ArrayList<>();

    public SelectQuiz() {
        setTitle("Select Quiz");
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        JLabel heading = new JLabel("Select a Quiz to Attempt");
        heading.setFont(new Font("Verdana", Font.BOLD, 22));
        heading.setForeground(new Color(30, 144, 254));
        heading.setBounds(100, 30, 400, 40);
        add(heading);

        JLabel lblQuiz = new JLabel("Choose Quiz:");
        lblQuiz.setFont(new Font("Tahoma", Font.PLAIN, 18));
        lblQuiz.setBounds(80, 120, 150, 30);
        add(lblQuiz);

        quizList = new JComboBox<>();
        quizList.setFont(new Font("Tahoma", Font.PLAIN, 16));
        quizList.setBounds(220, 120, 250, 30);
        add(quizList);

        startBtn = new JButton("Start Quiz");
        startBtn.setBounds(150, 200, 120, 35);
        startBtn.setBackground(new Color(34, 139, 34));
        startBtn.setForeground(Color.WHITE);
        startBtn.addActionListener(this);
        add(startBtn);

        backBtn = new JButton("Back");
        backBtn.setBounds(300, 200, 100, 35);
        backBtn.setBackground(new Color(178, 34, 34));
        backBtn.setForeground(Color.WHITE);
        backBtn.addActionListener(this);
        add(backBtn);

        loadQuizzes();

        setSize(550, 350);
        setLocation(600, 300);
        setVisible(true);
    }

    private void loadQuizzes() {
        try {
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/quiz_app", "root", "Sanika@29");
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT id, title FROM quizzes");

            while (rs.next()) {
                quizIds.add(rs.getInt("id"));
                quizList.addItem(rs.getString("title"));
            }

            if (quizIds.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No quizzes available. Please create one first.");
            }

            con.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading quizzes: " + e.getMessage());
        }
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == startBtn) {
            if (quizIds.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No quizzes available to start!");
                return;
            }
            int index = quizList.getSelectedIndex();
            int selectedQuizId = quizIds.get(index);

            setVisible(false);
            new QuizWindow(selectedQuizId); // next screen for attempting the quiz
        } else if (ae.getSource() == backBtn) {
            setVisible(false);
            new Login();
        }
    }

    public static void main(String[] args) {
        new SelectQuiz();
    }
}


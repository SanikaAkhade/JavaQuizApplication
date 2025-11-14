/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ScoreDatabase;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class ScoreDatabase {

    private static final String URL = "jdbc:mysql://localhost:3306/quiz_app";
    private static final String USER = "root"; // your MySQL username
    private static final String PASSWORD = "Sanika@29"; // your MySQL password

    public static void saveScore(String username, int score, int totalQuestions) {
        String query = "INSERT INTO scores (username, score, total_questions) VALUES (?, ?, ?)";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, username);
            ps.setInt(2, score);
            ps.setInt(3, 10); // assuming quiz always has 10 questions

            ps.executeUpdate();
            System.out.println("✅ Score saved successfully for " + username);

            ps.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

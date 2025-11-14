package quiz.application;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.*;

public class Login extends JFrame implements ActionListener {

    JButton btnCreateQuiz, btnRules, btnSelectQuiz, back, btnLogin, btnRegister;
    JTextField tfUsername;
    JPasswordField pfPassword;

    Login() {
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/login.jpeg"));
        JLabel image = new JLabel(i1);
        image.setBounds(0, 0, 600, 500);
        add(image);

        JLabel heading = new JLabel("Simple Minds");
        heading.setBounds(750, 60, 300, 45);
        heading.setFont(new Font("Viner Hand ITC", Font.BOLD, 40));
        heading.setForeground(new Color(30, 144, 254));
        add(heading);

        // 🔹 Username Label and Field
        JLabel lblUsername = new JLabel("Username:");
        lblUsername.setBounds(810, 150, 200, 25);
        lblUsername.setFont(new Font("Mongolian Baiti", Font.BOLD, 16));
        lblUsername.setForeground(new Color(30, 144, 254));
        add(lblUsername);

        tfUsername = new JTextField();
        tfUsername.setBounds(735, 180, 300, 25);
        tfUsername.setFont(new Font("Times New Roman", Font.BOLD, 18));
        add(tfUsername);

        // 🔹 Password Label and Field
        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setBounds(810, 220, 200, 25);
        lblPassword.setFont(new Font("Mongolian Baiti", Font.BOLD, 16));
        lblPassword.setForeground(new Color(30, 144, 254));
        add(lblPassword);

        pfPassword = new JPasswordField();
        pfPassword.setBounds(735, 250, 300, 25);
        add(pfPassword);

        // ✅ Login Button
        btnLogin = new JButton("Login");
        btnLogin.setBounds(735, 290, 140, 30);
        btnLogin.setBackground(new Color(30, 144, 254));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.addActionListener(this);
        add(btnLogin);

        // ✅ Register Button
        btnRegister = new JButton("Register");
        btnRegister.setBounds(895, 290, 140, 30);
        btnRegister.setBackground(new Color(34, 139, 34));
        btnRegister.setForeground(Color.WHITE);
        btnRegister.addActionListener(e -> {
            setVisible(false);
            new Register(); // Opens registration page
        });
        add(btnRegister);

        // ✅ Create Quiz Button
        btnCreateQuiz = new JButton("Create Quiz");
        btnCreateQuiz.setBounds(735, 340, 150, 30);
        btnCreateQuiz.setBackground(new Color(34, 139, 34));
        btnCreateQuiz.setForeground(Color.WHITE);
        btnCreateQuiz.addActionListener(this);
        add(btnCreateQuiz);

        // ✅ Rules Button
        btnRules = new JButton("Rules");
        btnRules.setBounds(915, 340, 120, 30);
        btnRules.setBackground(new Color(30, 144, 254));
        btnRules.setForeground(Color.WHITE);
        btnRules.addActionListener(this);
        add(btnRules);

        // ✅ Take Quiz Button
        btnSelectQuiz = new JButton("Take Quiz");
        btnSelectQuiz.setBounds(820, 390, 150, 30);
        btnSelectQuiz.setBackground(new Color(0, 128, 0));
        btnSelectQuiz.setForeground(Color.WHITE);
        btnSelectQuiz.addActionListener(e -> {
            setVisible(false);
            new SelectQuiz();
        });
        add(btnSelectQuiz);

        // ✅ Back Button
        back = new JButton("Back");
        back.setBounds(820, 440, 150, 30);
        back.setBackground(new Color(178, 34, 34));
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);

        setSize(1200, 550);
        setLocation(200, 100);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == btnLogin) {
            loginUser();
        } else if (ae.getSource() == btnCreateQuiz) {
            setVisible(false);
            new CreateQuiz();
        } else if (ae.getSource() == btnRules) {
            setVisible(false);
            new Rules("User");
        } else if (ae.getSource() == back) {
            setVisible(false);
        }
    }

    private void loginUser() {
        String username = tfUsername.getText().trim();
        String password = new String(pfPassword.getPassword()).trim();

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both username and password!");
            return;
        }

        try {
            Conn c = new Conn();
            PreparedStatement ps = c.c.prepareStatement("SELECT password_hash, salt FROM users WHERE username = ?");
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String storedHash = rs.getString("password_hash");
                String salt = rs.getString("salt");

                String inputHash = PasswordUtils.hashPassword(password, salt);


                if (storedHash.equals(inputHash)) {
                    JOptionPane.showMessageDialog(this, "✅ Login Successful!");
                    setVisible(false);
                    new SelectQuiz();
                } else {
                    JOptionPane.showMessageDialog(this, "❌ Incorrect password!");
                }
            } else {
                JOptionPane.showMessageDialog(this, "⚠️ User not found! Please register first.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Database Error: " + e.getMessage());
        }
    }

    // ✅ Password hashing with SHA-256 and salt
    private String hashPassword(String password, String salt) throws NoSuchAlgorithmException {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        String saltedPassword = salt + password;
        byte[] hashBytes = md.digest(saltedPassword.getBytes());
        StringBuilder sb = new StringBuilder();
        for (byte b : hashBytes) sb.append(String.format("%02x", b));
        return sb.toString();
    }

    public static void main(String[] args) {
        new Login();
    }
}




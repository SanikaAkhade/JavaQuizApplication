package quiz.application;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Register extends JFrame implements ActionListener {

    JTextField txtUsername;
    JPasswordField txtPassword, txtConfirmPassword;
    JButton btnRegister, btnLogin;

    public Register() {
        setTitle("Quiz App - Register");
        setSize(400, 350);
        setLocation(600, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblTitle = new JLabel("Create an Account");
        lblTitle.setFont(new Font("Tahoma", Font.BOLD, 20));
        lblTitle.setBounds(100, 20, 250, 30);
        add(lblTitle);

        JLabel lblUsername = new JLabel("Username:");
        lblUsername.setBounds(50, 80, 100, 25);
        add(lblUsername);

        txtUsername = new JTextField();
        txtUsername.setBounds(160, 80, 160, 25);
        add(txtUsername);

        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setBounds(50, 120, 100, 25);
        add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(160, 120, 160, 25);
        add(txtPassword);

        JLabel lblConfirm = new JLabel("Confirm Password:");
        lblConfirm.setBounds(50, 160, 130, 25);
        add(lblConfirm);

        txtConfirmPassword = new JPasswordField();
        txtConfirmPassword.setBounds(180, 160, 140, 25);
        add(txtConfirmPassword);

        btnRegister = new JButton("Register");
        btnRegister.setBounds(80, 220, 100, 30);
        btnRegister.addActionListener(this);
        add(btnRegister);

        btnLogin = new JButton("Login");
        btnLogin.setBounds(200, 220, 100, 30);
        btnLogin.addActionListener(this);
        add(btnLogin);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnRegister) {
            registerUser();
        } else if (e.getSource() == btnLogin) {
            new Login(); // Navigate to Login page
            setVisible(false);
        }
    }

    private void registerUser() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());
        String confirmPassword = new String(txtConfirmPassword.getPassword());

        if (username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required!");
            return;
        }

        if (!password.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(this, "Passwords do not match!");
            return;
        }

        try {
            Conn c = new Conn();

            // Check if username already exists
            String checkQuery = "SELECT * FROM users WHERE username = ?";
            PreparedStatement pstCheck = c.c.prepareStatement(checkQuery);
            pstCheck.setString(1, username);
            ResultSet rs = pstCheck.executeQuery();
            if (rs.next()) {
                JOptionPane.showMessageDialog(this, "Username already exists!");
                return;
            }

            // Generate salt and hash
            String salt = PasswordUtils.getSalt();
            String hashedPassword = PasswordUtils.hashPassword(password, salt);

            // Insert into DB
            String insertQuery = "INSERT INTO users (username, password_hash, salt) VALUES (?, ?, ?)";
            PreparedStatement pst = c.c.prepareStatement(insertQuery);
            pst.setString(1, username);
            pst.setString(2, hashedPassword);
            pst.setString(3, salt);
            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Registration successful!");
            new Login(); // Redirect to login page
            setVisible(false);

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new Register();
    }
}


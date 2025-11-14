package quiz.application;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Rules extends JFrame implements ActionListener {

    String name;
    JButton start, back;

    Rules(String name) {
        this.name = name;
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel heading = new JLabel("Welcome " + name + " to the Quiz Challenge");
        heading.setBounds(50, 20, 700, 30);
        heading.setFont(new Font("Viner Hand ITC", Font.BOLD, 28));
        heading.setForeground(new Color(30, 144, 254));
        add(heading);

        JLabel rules = new JLabel();
        rules.setBounds(20, 90, 700, 350);
        rules.setFont(new Font("Tahoma", Font.PLAIN, 16));
        rules.setText(
            "<html>" +
                "1. Read each question carefully before selecting your answer." + "<br><br>" +
                "2. Once you move to the next question, you cannot go back." + "<br><br>" +
                "3. Each question carries equal marks unless stated otherwise." + "<br><br>" +
                "4. Avoid closing or refreshing the quiz window during the attempt." + "<br><br>" +
                "5. Ensure a stable internet connection and sufficient power supply." + "<br><br>" +
                "6. Do not attempt to use unfair means — your activity may be monitored." + "<br><br>" +
                "7. Submit your answers within the allotted time. The quiz will end automatically after time expires." + "<br><br>" +
                "8. Once the quiz is completed, your score will be displayed on the screen." + "<br><br>" +
            "</html>"
        );
        add(rules);

        back = new JButton("Back");
        back.setBounds(250, 500, 100, 30);
        back.setBackground(new Color(30, 144, 254));
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);

        start = new JButton("Start");
        start.setBounds(400, 500, 100, 30);
        start.setBackground(new Color(30, 144, 254));
        start.setForeground(Color.WHITE);
        start.addActionListener(this);
        add(start);

        setSize(800, 650);
        setLocation(350, 100);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == start) {
            setVisible(false);
            new Quiz(name);
        } else {
            setVisible(false);
            new Login();
        }
    }

    public static void main(String[] args) {
        new Rules("User");
    }
}

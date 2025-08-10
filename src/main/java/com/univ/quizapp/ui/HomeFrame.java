package com.univ.quizapp.ui;

import com.univ.quizapp.ui.student.StudentHomeFrame;
import com.univ.quizapp.ui.teacher.TeacherHomeFrame;

import javax.swing.*;
import java.awt.*;

public class HomeFrame extends JFrame {
    public HomeFrame() {
        super("QuizApp - Accueil");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(420, 220);
        setLocationRelativeTo(null);

        JButton teacherBtn = new JButton("Je suis Enseignant");
        JButton studentBtn = new JButton("Je suis Étudiant");

        teacherBtn.addActionListener(e -> {
            new TeacherHomeFrame().setVisible(true);
            dispose();
        });
        studentBtn.addActionListener(e -> {
            new StudentHomeFrame().setVisible(true);
            dispose();
        });

        JPanel p = new JPanel(new GridLayout(3, 1, 8, 8));
        p.setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));
        p.add(new JLabel("Bienvenue sur QuizApp", SwingConstants.CENTER));
        p.add(teacherBtn);
        p.add(studentBtn);
        setContentPane(p);
    }
}

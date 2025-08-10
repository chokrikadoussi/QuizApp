package com.univ.quizapp.ui.student;

import javax.swing.*;
import java.awt.*;

public class StudentHomeFrame extends JFrame {
    public StudentHomeFrame() {
        super("QuizApp - Étudiant");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(800, 500);
        setLocationRelativeTo(null);

        JButton takeQuiz = new JButton("Passer le quiz sélectionné");
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(takeQuiz);

        JTable table = new JTable(); // TODO: set model
        add(top, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
    }
}

package com.univ.quizapp.ui.teacher;

import javax.swing.*;
import java.awt.*;

public class TeacherHomeFrame extends JFrame {
    public TeacherHomeFrame() {
        super("QuizApp - Enseignant");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(800, 500);
        setLocationRelativeTo(null);

        JButton newQuiz = new JButton("Nouveau Quiz");
        JButton editQuiz = new JButton("Éditer");
        JButton deleteQuiz = new JButton("Supprimer");
        JButton publishQuiz = new JButton("Publier/Dépublier");
        JButton gradeBtn = new JButton("Copies");

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(newQuiz); top.add(editQuiz); top.add(deleteQuiz); top.add(publishQuiz); top.add(gradeBtn);

        JTable table = new JTable(); // TODO: set model
        add(top, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
    }
}

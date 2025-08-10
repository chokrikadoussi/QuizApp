package com.univ.quizapp.app;

import com.formdev.flatlaf.FlatLightLaf;
import com.univ.quizapp.ui.HomeFrame;

import javax.swing.*;

/** Entry point for the QuizApp Swing application. */
public class QuizApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                // Optional modern Look & Feel
                FlatLightLaf.setup();
            } catch (Throwable ignored) {}
            new HomeFrame().setVisible(true);
        });
    }
}

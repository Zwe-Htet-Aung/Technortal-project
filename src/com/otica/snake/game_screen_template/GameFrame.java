package com.otica.snake.game_screen_template;

import javax.swing.*;

public class GameFrame {

    JFrame frame;

    public GameFrame(JPanel panel, String title, boolean is_Resizable){

        frame = new JFrame();
        frame.add(panel);
        frame.pack();
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setTitle(title);
        frame.setResizable(is_Resizable);
        frame.setVisible(true);
    }
}

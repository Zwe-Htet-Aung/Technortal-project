package com.otica.snake.game_screen_template;

import com.otica.snake.game_screen_template.helper.RenderCallback;

import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel{

    private RenderCallback renderCallback;

    public GamePanel(int gameWidth, int gameHeight){

        setPreferredSize(new Dimension(gameWidth,gameHeight));
        setBackground(Color.BLACK);
    }

    public void setRenderCallback(RenderCallback renderCallback){
        this.renderCallback = renderCallback;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        renderCallback.render(g);
    }
}

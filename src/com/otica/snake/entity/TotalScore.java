package com.otica.snake.entity;

import com.otica.snake.game_obj.GameObj;

import java.awt.*;

import static com.otica.snake.constants.GameConstants.*;

public class TotalScore extends GameObj {

    @Override
    public void render(Graphics g) {

        gameOver(g);
    }

    @Override
    public void update() {

    }

    public void gameOver(Graphics g){

        // Score
        g.setColor(Color.red);
        g.setFont(new Font("Ink Free", Font.BOLD, 40));
        FontMetrics metrics1 = g.getFontMetrics(g.getFont());
        g.drawString("Score: " + applesEaten,
                (GAME_WIDTH - metrics1.stringWidth("Score: " + applesEaten)) / 2,
                g.getFont().getSize());

        // Game Over text
        g.setColor(Color.red);
        g.setFont(new Font("Ink Free", Font.BOLD, 75));
        FontMetrics metrics2 = g.getFontMetrics(g.getFont());
        g.drawString("Game Over",
                (GAME_WIDTH - metrics2.stringWidth("Game Over")) / 2,
                GAME_HEIGHT / 2);
    }

}

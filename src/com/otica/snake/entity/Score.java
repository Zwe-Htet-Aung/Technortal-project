package com.otica.snake.entity;

import com.otica.snake.game_obj.GameObj;

import java.awt.*;

import static com.otica.snake.constants.GameConstants.GAME_WIDTH;
import static com.otica.snake.constants.GameConstants.applesEaten;

public class Score extends GameObj {

    @Override
    public void render(Graphics g) {

        // draw score
        g.setColor(Color.red);
        g.setFont(new Font("Ink Free", Font.BOLD, 40));
        FontMetrics metrics = g.getFontMetrics(g.getFont());
        g.drawString("Score: " + applesEaten,
                (GAME_WIDTH - metrics.stringWidth("Score: " + applesEaten)) / 2,
                g.getFont().getSize());
    }

    @Override
    public void update() {

    }
}

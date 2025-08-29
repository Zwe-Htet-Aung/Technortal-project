package com.otica.snake.entity;

import com.otica.snake.game_obj.GameObj;

import java.awt.*;
import java.util.Random;

import static com.otica.snake.constants.GameConstants.*;

public class Apple extends GameObj {

    int appleX;          // food X position
    int appleY;          // food Y position
    Random random = new Random();

    public Apple(int appleX, int appleY){
        this.appleX = appleX;
        this.appleY = appleY;
    }

    @Override
    public void render(Graphics g) {

        // draw apple
        g.setColor(Color.red);
        g.fillOval(appleX, appleY, UNIT_SIZE, UNIT_SIZE);
    }

    @Override
    public void update() {
        if ((x[0] == appleX) && (y[0] == appleY)) {
            bodyParts++;
            applesEaten++;
            newApple();
        }
    }

    public void newApple() {
        appleX = random.nextInt((int) (GAME_WIDTH / UNIT_SIZE)) * UNIT_SIZE;
        appleY = random.nextInt((int) (GAME_HEIGHT / UNIT_SIZE)) * UNIT_SIZE;
    }

}

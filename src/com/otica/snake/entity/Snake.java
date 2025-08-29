package com.otica.snake.entity;

import com.otica.snake.game_obj.GameObj;

import java.awt.*;

import static com.otica.snake.constants.GameConstants.*;
import static com.otica.snake.game_screen_template.GameLoop.gameLoopThread;

public class Snake extends GameObj {


    private Direction direction;

    public Snake(Direction direction){
        this.direction = direction;
    }

    @Override
    public void render(Graphics g) {

        // draw snake
        for (int i = 0; i < bodyParts; i++) {
            if (i == 0) {
                g.setColor(Color.green); // head
                g.fillRect(x[i], y[i], UNIT_SIZE, UNIT_SIZE);
            } else {
                g.setColor(new Color(45, 180, 0)); // body
                g.fillRect(x[i], y[i], UNIT_SIZE, UNIT_SIZE);
            }
        }
    }

    @Override
    public void update() {

        snakeMoveOnDirection();
        checkCollisions();
    }

    private void snakeMoveOnDirection(){

        for (int i = bodyParts; i > 0; i--) {
            x[i] = x[i - 1];
            y[i] = y[i - 1];
        }

        switch (direction) {
            case UP:
                y[0] = y[0] - UNIT_SIZE;
                break;
            case DOWN:
                y[0] = y[0] + UNIT_SIZE;
                break;
            case LEFT:
                x[0] = x[0] - UNIT_SIZE;
                break;
            case RIGHT:
                x[0] = x[0] + UNIT_SIZE;
                break;
        }

    }

    public void updateDirection(Direction direction) {
        this.direction = direction;
    }

    public void checkCollisions() {
        // check if head collides with body
        for (int i = bodyParts; i > 0; i--) {
            if ((x[0] == x[i]) && (y[0] == y[i])) {
                isGameRunning = false;
                isGameOver = true;
            }
        }

        // check if head touches left border
        if (x[0] < 0)
        {
            isGameRunning = false;
            isGameOver = true;
        }
        // check if head touches right border
        if (x[0] >= GAME_WIDTH) {
            isGameRunning = false;
            isGameOver = true;
        }
        // check if head touches top border
        if (y[0] < 0) {
            isGameRunning = false;
            isGameOver = true;
        }
        // check if head touches bottom border
        if (y[0] >= GAME_HEIGHT){
            isGameRunning = false;
            isGameOver = true;
        }

        if (!isGameRunning) {
//            gameLoopThread.stop();
        }
    }
}

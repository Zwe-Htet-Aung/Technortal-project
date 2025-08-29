package com.otica.snake.game_screen_template.listener;

import com.otica.snake.GameWorld;
import com.otica.snake.entity.Direction;

import java.awt.event.KeyEvent;

public class KeyListener implements java.awt.event.KeyListener {

    private GameWorld gameWorld;

    public KeyListener(GameWorld gameWorld){

        this.gameWorld = gameWorld;
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {

        switch (e.getKeyCode()){
            case KeyEvent.VK_UP -> gameWorld.getSnake().updateDirection(Direction.UP);
            case KeyEvent.VK_DOWN -> gameWorld.getSnake().updateDirection(Direction.DOWN);
            case KeyEvent.VK_LEFT -> gameWorld.getSnake().updateDirection(Direction.LEFT);
            case KeyEvent.VK_RIGHT -> gameWorld.getSnake().updateDirection(Direction.RIGHT);
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {

    }
}

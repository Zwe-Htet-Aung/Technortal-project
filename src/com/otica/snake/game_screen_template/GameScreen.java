package com.otica.snake.game_screen_template;

import com.otica.snake.GameWorld;
import com.otica.snake.entity.Direction;
import com.otica.snake.game_screen_template.helper.RenderCallback;
import com.otica.snake.game_screen_template.helper.UpdateCallback;
import com.otica.snake.game_screen_template.listener.KeyListener;

public class GameScreen {

    private GamePanel gamePanel;
    private GameFrame gameFrame;
    private GameWorld gameWorld;
    private GameLoop gameLoop;

    public GameScreen(String title, int width, int height, boolean isResizable, GameWorld gameWorld){

        this.gameWorld = gameWorld;

        KeyListener keyListener = new KeyListener(this.gameWorld);
        gamePanel = new GamePanel(width,height);
        gamePanel.addKeyListener(keyListener);
        gameFrame = new GameFrame(gamePanel, title, isResizable);
        gamePanel.setFocusable(true);
        gameLoop = new GameLoop(gamePanel);
    }

    public void setGameCallbacks(RenderCallback renderCallback, UpdateCallback updateCallback){

        gamePanel.setRenderCallback(renderCallback);
        gameLoop.setUpdateCallback(updateCallback);
    }

    public void startGame(){

        gameLoop.start();
    }
}

package com.otica.snake.game_screen_template;

import com.otica.snake.GameWorld;
import com.otica.snake.game_screen_template.helper.UpdateCallback;

import java.awt.*;

import static com.otica.snake.constants.GameConstants.*;

public class GameLoop implements Runnable {

    private GamePanel gamePanel;
    public static Thread gameLoopThread;

    private final int UPDATE_INTERVAL = 100_000_000; // 100 ms in nanoseconds

    private final int FPS = 60; // Frame Per Second
    private long currentTimeTrackingFPS;
    private long recentTimeTrackingFPS;
    private long currentTimeTrackingUPS; // Update Per Second
    private long recentTimeTrackingUPS;
    private int fpsCounter;
    private int upsCouter;
    private UpdateCallback updateCallback;

    public GameLoop(GamePanel gamePanel) {

        this.gamePanel = gamePanel;
    }

    public void setUpdateCallback(UpdateCallback updateCallback){

        this.updateCallback = updateCallback;
    }

    public void start() {

        if (isGameRunning) {
            return;
        }

        isGameRunning = true;
        gameLoopThread = new Thread(this);
        gameLoopThread.start();
    }

    @Override
    public void run() {
        while (isGameRunning) {
            currentTimeTrackingUPS = System.nanoTime();
            if (currentTimeTrackingUPS - recentTimeTrackingUPS >= UPDATE_INTERVAL) {
                // update game state
                updateCallback.update();

                // request repaint
                gamePanel.repaint();

                upsCouter++;
                recentTimeTrackingUPS = currentTimeTrackingUPS;
            }

            // fps tracker (optional)
            currentTimeTrackingFPS = System.nanoTime();
            if (currentTimeTrackingFPS - recentTimeTrackingFPS >= 1_000_000_000) {
//            System.out.println("UPS : " + upsCouter);
                upsCouter = 0;
                recentTimeTrackingFPS = currentTimeTrackingFPS;
            }
        }

    }

}


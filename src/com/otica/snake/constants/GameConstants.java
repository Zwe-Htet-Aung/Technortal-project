package com.otica.snake.constants;

public class GameConstants {

    public static final String GAME_TITLE = "Green Snake";
    public static final int GAME_WIDTH = 600;
    public static final int GAME_HEIGHT = 600;
    public static final boolean IS_RESIZEABLE = false;
    public static final int UNIT_SIZE = 25;
    public static final int GAME_UNITS = (GAME_WIDTH * GAME_HEIGHT) / UNIT_SIZE;
    public static final int DELAY = 100;

    public static boolean isGameRunning;
    public static boolean isGameOver;

    public static final int x[] = new int[GAME_UNITS]; // snake body X positions
    public static final int y[] = new int[GAME_UNITS]; // snake body Y positions

    public static int bodyParts = 6; // initial snake lenght

    public static int applesEaten;     // score

}

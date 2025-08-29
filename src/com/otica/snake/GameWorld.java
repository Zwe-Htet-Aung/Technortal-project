package com.otica.snake;

import com.otica.snake.entity.*;
import com.otica.snake.game_obj.GameObj;
import com.otica.snake.game_screen_template.GameScreen;
import com.otica.snake.game_screen_template.helper.RenderCallback;
import com.otica.snake.game_screen_template.helper.UpdateCallback;

import java.awt.*;
import java.util.Random;

import static com.otica.snake.constants.GameConstants.*;

public class GameWorld implements RenderCallback, UpdateCallback {

    private GameScreen gameScreen;
    Random random = new Random();
    GameObj snake;
    GameObj apple;
    GameObj score;
    GameObj totalScore;


    public GameWorld(){

        loadResources();
         gameScreen = new GameScreen(GAME_TITLE, GAME_WIDTH, GAME_HEIGHT, IS_RESIZEABLE,this);
         gameScreen.setGameCallbacks(this,this);
         gameScreen.startGame();
    }

    private void loadResources(){

        apple = new Apple(random.nextInt((int) (GAME_WIDTH / UNIT_SIZE)) * UNIT_SIZE ,random.nextInt((int) (GAME_HEIGHT / UNIT_SIZE)) * UNIT_SIZE);
        snake = new Snake(Direction.RIGHT);
        score = new Score();
        totalScore = new TotalScore();
    }

    @Override
    public void render(Graphics g) {

        if (isGameOver){
            totalScore.render(g);
        }else {
            apple.render(g);
            snake.render(g);
            score.render(g);
        }

    }

    @Override
    public void update() {

        snake.update();
        apple.update();
    }

    public Snake getSnake(){
        return (Snake) snake;
    }

    public TotalScore getTotalScore(){
        return (TotalScore) totalScore;
    }
}

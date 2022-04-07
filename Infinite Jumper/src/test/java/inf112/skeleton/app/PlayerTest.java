package inf112.skeleton.app;

import com.badlogic.gdx.Gdx;
import entities.*;
import map.GameMap;
import map.TiledGameMap;
import org.junit.jupiter.api.*;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.event.KeyEvent;

public class PlayerTest{
    Entity entity;
    GameMap gameMap;
    Player testPlayer;



    void newGame(){
        gameMap = new TiledGameMap();
        for (Entity en : gameMap.entities)
            if (entity instanceof Player){
                testPlayer = (Player) en;
            }
    }

    @BeforeEach
    void resetPosition(){
        newGame();
    }

    @Test
    void testMoveLeft(){
        float startPos;
        startPos = testPlayer.posX();
        Gdx.input.isKeyPressed(KeyEvent.VK_RIGHT);
        Assertions.assertTrue(startPos > testPlayer.posX());
    }
    @Test
    void testMoveRight(){
        float startPos;
        startPos = testPlayer.posX();
        Gdx.input.isKeyPressed(KeyEvent.VK_RIGHT);
        Assertions.assertTrue(startPos < testPlayer.posX());
    }
    @Test
    void testMoveJump() {
        float startPos;
        startPos = testPlayer.posY();
        Gdx.input.isKeyPressed(KeyEvent.VK_UP);
        Assertions.assertTrue(startPos < testPlayer.posY());
    }


}

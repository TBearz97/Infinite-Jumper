package inf112.skeleton.app;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import com.badlogic.gdx.maps.tiled.TiledMap;
import entities.*;

import entities.Character;
import entities.PlayerController;
import gui.D2game;
import map.GameMap;
import map.TiledGameMap;
import org.junit.jupiter.api.*;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.event.KeyEvent;

public class PlayerTest{
    Entity entity;
    GameMap gameMap;
    Character testPlayer;



    void newGame(){
        gameMap = new TiledGameMap();
        for (Entity en : gameMap.entities)
            if (entity instanceof Character){
                testPlayer = (Character) en;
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

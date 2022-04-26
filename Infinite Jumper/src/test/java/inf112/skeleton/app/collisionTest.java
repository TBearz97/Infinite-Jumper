package inf112.skeleton.app;

//import com.badlogic.gdx.Game;
//import com.badlogic.gdx.Gdx;
//import com.badlogic.gdx.Graphics;
import entities.Entity;
import entities.Platform;
import entities.Player;
import map.GameMap;
//import map.TiledGameMap;
import org.junit.jupiter.api.*;

//import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;


public class collisionTest {
    Entity entity;
    GameMap gameMap;
    Player testPlayer;



    void newGame() {
//        gameMap = new TiledGameMap();

    }

    @BeforeEach
    void beforeEach(){
        newGame();
    }

    @Test
    void testCollision(){
        gameMap.entities.clear();
        gameMap.entities.add(new Platform(100, 100, gameMap, 32));
        gameMap.entities.add(new Platform(100, 100, gameMap, 32));
        for (Entity plat: gameMap.entities ){
            Assertions.assertTrue(plat.collidesWith(entity));
        }


    }

    @Test
    void testGrounded(){
        for (Entity en : gameMap.entities)
            if (entity instanceof Player){
                testPlayer = (Player) en;
            }

        assertTrue(testPlayer.isGrounded());

    }
}

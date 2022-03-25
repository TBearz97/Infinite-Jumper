package inf112.skeleton.app;

import static org.junit.jupiter.api.Assertions.*;

import com.badlogic.gdx.Screen;
import entities.PlayableEntity;
import gui.PlatformerGame;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class scoreTest {
    int Test = 0;

    @BeforeAll
    static void setUpBeforeAll() {

    }

    @Test
    void testScore(){
        assertEquals(Test, PlatformerGame.score);
    }
}

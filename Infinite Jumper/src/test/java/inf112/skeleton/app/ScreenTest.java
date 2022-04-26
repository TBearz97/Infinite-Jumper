package inf112.skeleton.app;

//import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class ScreenTest {



    void newGame() {
        gui.Main.main(new String[] {"arg1"});

    }

    @BeforeEach
    void beforeEach() {
        newGame();
    }

    @Test
    void width(){
        Gdx.app.exit();
        assertEquals(500, Gdx.graphics.getWidth());
    }

    @Test
    void height(){
        Gdx.app.exit();
        assertEquals(500,Gdx.graphics.getWidth());
    }



}


package inf112.skeleton.app;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class D2game extends Game{
    public SpriteBatch batch;
	@Override
	public void create() {
		
		batch = new SpriteBatch();
		this.setScreen(new GUI(this)); //Sets new screen to GUI
		
	}

} 

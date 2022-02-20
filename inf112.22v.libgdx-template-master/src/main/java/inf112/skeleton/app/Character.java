package inf112.skeleton.app;

import java.util.HashMap;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Character extends Entity{
	
	private static final int SPEED = 80;
	Texture image;
	HashMap<String, Texture> animationStates;

	public Character(float x, float y, GameMap map) {
		super(x, y, EntityType.Character, map);
		
		animationStates = new HashMap<String, Texture>();
		animationStates.put("idle", new Texture("characterIdle.png"));
		animationStates.put("run", new Texture("characterJump.png"));
		animationStates.put("jump", new Texture("characterJump.png"));
		
		image = animationStates.get("idle");
	}
	


	@Override
	public void render(SpriteBatch batch) {
		if (Gdx.input.isKeyPressed(Keys.LEFT) || Gdx.input.isKeyPressed(Keys.A)) {
			
			float amount = 0 - Gdx.graphics.getDeltaTime() * SPEED;
			if (moveX(amount))
				image = animationStates.get("run");
			}	
		else if (Gdx.input.isKeyPressed(Keys.RIGHT) || Gdx.input.isKeyPressed(Keys.D)) {
			
			float amount = Gdx.graphics.getDeltaTime() * SPEED;
			if (moveX(amount))
				image = animationStates.get("run");
			}
		
		else {
			if (image.toString() == "characterJump.png") 
				image = animationStates.get("idle");
		}
		batch.draw(image, (int) pos.x, (int) pos.y, getWidth(), getHeight());	
	}

}

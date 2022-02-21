package inf112.skeleton.app;

import java.util.HashMap;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Character extends Entity{

	public static final int SPEED = 80;
	Texture image;
	HashMap<String, Texture> animationStates = new HashMap<String, Texture>();
	private int animationFrames = 10;
	private int animationTracker = 0;

	public Character(float x, float y, GameMap map) {
		super(x, y, EntityType.Character, map);

		animationStates.put("idle", new Texture("characterIdle.png"));
		animationStates.put("run1", new Texture("characterRun1.png"));
		animationStates.put("run2", new Texture("characterJump.png"));
		animationStates.put("jump", new Texture("characterJump.png"));

		image = animationStates.get("idle");
	}
	

	@Override
	public void render(SpriteBatch batch) {
		
		// if the character is airborn without having jumped (walked off a ledge etc), accelerate downwards until the ground is reached
		if (velocityY == 0 && !tryNewY((float) -1)) update(Gdx.graphics.getDeltaTime(), (float) -10); 
		
		// Accelerate upwards (jump) if its legal (the player is currently on the ground)
		if (Gdx.input.isKeyJustPressed(Keys.SPACE) && isGrounded()) {
			update(Gdx.graphics.getDeltaTime(), (float) 400);
			image = animationStates.get("jump");
		}
		
		// Pull character downwards after jumping to simulate gravity
		if (!isGrounded()) {
			update(Gdx.graphics.getDeltaTime(), (float) -10);
		}

		
		
		// Move according to key press and update animation accordingly
		if (Gdx.input.isKeyPressed(Keys.LEFT) || Gdx.input.isKeyPressed(Keys.A)) {

			float amount = 0 - Gdx.graphics.getDeltaTime() * SPEED;
			if (moveX(amount) && isGrounded()) {
				updateRunAnimation();
			}
		}
		else if (Gdx.input.isKeyPressed(Keys.RIGHT) || Gdx.input.isKeyPressed(Keys.D)) {

			float amount = Gdx.graphics.getDeltaTime() * SPEED;
			if (moveX(amount) && isGrounded()) {
				updateRunAnimation();
			}

		}
		
		// If the character is not moving and is on the ground, enter idle animation
		else {
			if (isGrounded())
				image = animationStates.get("idle");
		}
		batch.draw(image, (int) pos.x, (int) pos.y, getWidth(), getHeight());
	}


	/**
	 * Help-method which updates the running animation every 10 frames
	 */
	private void updateRunAnimation() {
		if (image == animationStates.get("run1")) {
			if (animationTracker == animationFrames) {
				image = animationStates.get("run2");
				animationTracker = 0;
			}
			else animationTracker++;
		}
		else
		if (animationTracker == animationFrames) {
			image = animationStates.get("run1");
			animationTracker = 0;
		}
		else animationTracker++;
	}

}

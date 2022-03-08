package inf112.skeleton.app;

import java.util.HashMap;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.*;

public class Character extends Entity{

	public static final int SPEED = 80;
	public static int POSX = 0;
	public static int POSY = 0;
	Texture image;
	HashMap<String, Texture> animationStates = new HashMap<String, Texture>();
	private int animationFrames = 10;
	private int animationTracker = 0;
	public World world;

	public Character(float x, float y, GameMap map) {
		super(x, y, EntityType.Character, map);

		animationStates.put("idle", new Texture("res/character/characterIdle.png"));
		animationStates.put("run1", new Texture("res/character/characterRun1.png"));
		animationStates.put("run2", new Texture("res/character/characterRun2.png"));
		animationStates.put("jump", new Texture("res/character/characterJump.png"));

		image = animationStates.get("idle");
		
		Vector2 gravity = new Vector2(0, -10.0f);
		boolean doSleep = true;
		world = new World(gravity, doSleep);
	}



	@Override
	public void render(SpriteBatch batch) {
		if (velocityY == 0 && !tryNewY((float) -1)) update(Gdx.graphics.getDeltaTime(), (float) -10);

		if (Gdx.input.isKeyJustPressed(Keys.UP) && isGrounded()) {
			update(Gdx.graphics.getDeltaTime(), (float) 400);
			image = animationStates.get("jump");
		}
		if (!isGrounded()) {
			update(Gdx.graphics.getDeltaTime(), (float) -10);
		}

		if (Gdx.input.isKeyPressed(Keys.LEFT)) {

			float amount = 0 - Gdx.graphics.getDeltaTime() * SPEED;
			if (moveX(amount) && isGrounded()) {
				updateRunAnimation();

			}
		}
		else if (Gdx.input.isKeyPressed(Keys.RIGHT)) {

			float amount = Gdx.graphics.getDeltaTime() * SPEED;
			if (moveX(amount) && isGrounded()) {
				updateRunAnimation();
			}

		}
		else {
			if (isGrounded())
				image = animationStates.get("idle");
		}
		POSX = Math.round(pos.x);
		POSY = Math.round(pos.y);
		batch.draw(image, (int) pos.x, (int) pos.y, getWidth(), getHeight());
	}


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

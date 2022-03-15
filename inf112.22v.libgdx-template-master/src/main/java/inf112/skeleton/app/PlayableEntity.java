package inf112.skeleton.app;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public abstract class PlayableEntity extends Entity{

	public final int SPEED;
	public static int POSX = 0;
	public static int POSY = 0;
	private float jumpVelocity;
	private PlayerController controller;
	
	public PlayableEntity(float x, float y, GameMap map, float jumpVelocity, int SPEED, int JUMP, int LEFT, int RIGHT) {
		super(x, y, EntityType.Character, map);
		this.SPEED = SPEED;
		this.jumpVelocity = jumpVelocity;
		state = STATE.IDLE;
		controller = new PlayerController(this, JUMP, LEFT, RIGHT);
	}


	@Override
	public void render(SpriteBatch batch) {
		controller.receiveControllerInput();
		POSX = Math.round(pos.x);
		POSY = Math.round(pos.y);
		batch.draw(image, (int) pos.x, (int) pos.y, getWidth(), getHeight());
	}
	
	public float getJumpVelocity() {
		return jumpVelocity;
	}
	
	public float getGravitationalPull() {
		return gravitationalPull;
	}
	
	public int getSpeed() {
		return SPEED;
	}
}

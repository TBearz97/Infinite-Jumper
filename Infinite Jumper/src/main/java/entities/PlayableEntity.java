package entities;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import map.GameMap;

public abstract class PlayableEntity extends MovableEntity{

	public final int SPEED;
	private float jumpVelocity;
	private PlayerController controller;
	
	public PlayableEntity(float x, float y, GameMap map, float jumpVelocity, int SPEED, int JUMP, int LEFT, int RIGHT) {
		super(x, y, EntityType.Character, map);
		this.SPEED = SPEED;
		this.jumpVelocity = jumpVelocity;
		controller = new PlayerController(this, JUMP, LEFT, RIGHT);
		setState(STATE.IDLERIGHT);
	}


	@Override
	public void render(SpriteBatch batch) {
		controller.receiveControllerInput();
		batch.draw(image, (int) posX(), (int) posY(), getWidth(), getHeight());
	}
	
	public float getJumpVelocity() {
		return jumpVelocity;
	}
	
	
	public int getSpeed() {
		return SPEED;
	}
}

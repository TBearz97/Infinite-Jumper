package entities;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import map.GameMap;

public abstract class PlayableEntity extends MovableEntity{

	private float jumpVelocity;
	private PlayerController controller;
	
	public PlayableEntity(float x, float y, GameMap map, float jumpVelocity, int SPEED, int JUMP, int LEFT, int RIGHT) {
		super(x, y, EntityType.Character, map, SPEED);
		this.jumpVelocity = jumpVelocity;
		controller = new PlayerController(this, JUMP, LEFT, RIGHT);
		setState(STATE.IDLERIGHT);
	}


	@Override
	public void render(SpriteBatch batch) {
		controller.receiveControllerInput();
		super.render(batch);
	}
	
	public float getJumpVelocity() {
		return jumpVelocity;
	}
	
	
	public int getSpeed() {
		return SPEED;
	}
}

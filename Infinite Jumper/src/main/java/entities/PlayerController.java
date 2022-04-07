package entities;

import com.badlogic.gdx.Gdx;


public class PlayerController {
	private MovableEntity entity;
	private int JUMP;
	private int LEFT;
	private int RIGHT;
	private int jumpBufferFrames = 0;
	private boolean active = true;

	public PlayerController(MovableEntity entity, int JUMP, int LEFT, int RIGHT) {
		this.entity = entity;
		this.JUMP = JUMP;
		this.LEFT = LEFT;
		this.RIGHT = RIGHT;
	}

	public void receiveControllerInput() {
		if (active) {
			if (Gdx.input.isKeyPressed(LEFT))
				moveLeft();

			else if (Gdx.input.isKeyPressed(RIGHT))
				moveRight();
			if (Gdx.input.isKeyJustPressed(JUMP))
				jumpBufferFrames = 10;
			if (jumpBufferFrames >= 0)
				entity.jump();
			jumpBufferFrames--;
		}
	}
	
	public boolean directionalInput() {
		return Gdx.input.isKeyPressed(LEFT) || Gdx.input.isKeyPressed(RIGHT);
	}
	
	
	private void moveRight() {
		float amount = Gdx.graphics.getDeltaTime() * entity.getSpeed();
		if (entity.moveX(amount))
			entity.moveRight = true;
	}
	
	private void moveLeft() {
		float amount = 0 - Gdx.graphics.getDeltaTime() * entity.getSpeed();
		if (entity.moveX(amount))
			entity.moveRight = false;
	}
	
	public void setActive (boolean active) {
		this.active = active;
	}
}

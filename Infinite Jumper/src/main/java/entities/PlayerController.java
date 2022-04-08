package entities;

import com.badlogic.gdx.Gdx;


public class PlayerController {
	private MovableEntity entity;
	private int JUMP, LEFT, RIGHT, DOWN;
	private int jumpBufferFrames = 0;
	private int downBufferFrames = 0;
	private boolean active = true;
	private boolean down = false;

	public PlayerController(MovableEntity entity, int JUMP, int LEFT, int RIGHT, int DOWN) {
		this.entity = entity;
		this.JUMP = JUMP;
		this.LEFT = LEFT;
		this.RIGHT = RIGHT;
		this.DOWN = DOWN;
	}

	public void receiveControllerInput() {
		if (active) {
			if (Gdx.input.isKeyPressed(LEFT))
				moveLeft();

			else if (Gdx.input.isKeyPressed(RIGHT))
				moveRight();
			
			if (Gdx.input.isKeyJustPressed(JUMP))
				jumpBufferFrames = 10;
			
			else if (Gdx.input.isKeyJustPressed(DOWN)) {
				downBufferFrames = 10;
			}
			
			if (jumpBufferFrames > 0)
				jump();
			

			else if (downBufferFrames > 0) {
				down = true;
				fall();
			}
			else down = false;
			
			jumpBufferFrames--;
			downBufferFrames--;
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
	
	private void jump() {
		if (entity.isGrounded())
			entity.update(Gdx.graphics.getDeltaTime(), entity.getJumpVelocity());
	}
	
	private void fall() {
		if (entity.isGrounded())
			entity.update(Gdx.graphics.getDeltaTime(), -entity.getJumpVelocity()/4);
	}
	
	public void setActive(boolean active) {
		this.active = active;
	}
	
	public boolean allowPassThrough() {
		return down;
	}
}

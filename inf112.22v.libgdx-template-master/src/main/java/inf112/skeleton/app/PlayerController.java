package inf112.skeleton.app;

import com.badlogic.gdx.Gdx;
import inf112.skeleton.app.Entity.STATE;


public class PlayerController {
	private PlayableEntity entity;
	private int JUMP;
	private int LEFT;
	private int RIGHT;
	
	
	public PlayerController(PlayableEntity entity, int JUMP, int LEFT, int RIGHT) {
		this.entity = entity;
		this.JUMP = JUMP;
		this.LEFT = LEFT;
		this.RIGHT = RIGHT;
	}
	
	public void receiveControllerInput() {
		if (Gdx.input.isKeyJustPressed(JUMP) && jump()) {
			entity.setState(STATE.JUMPRIGHT);
		}
		
		if (Gdx.input.isKeyPressed(LEFT) && moveLeft()) {
			if (entity.isGrounded())
				entity.setState(STATE.RUNLEFT);
			else
				entity.setState(STATE.JUMPLEFT);
		}
		
		else if (Gdx.input.isKeyPressed(RIGHT) && moveRight()) {
			if (entity.isGrounded())
				entity.setState(STATE.RUNRIGHT);
			else
				entity.setState(STATE.JUMPRIGHT);
		}
		
		else if (entity.isGrounded()) {
			entity.setState(STATE.IDLE);
		}
	}
	
	private boolean jump() {
		if (entity.isGrounded()) {
			entity.update(Gdx.graphics.getDeltaTime(), entity.getJumpVelocity());
			return true;
		}
		return false;
	}
	
	
	private boolean moveRight() {
		float amount = Gdx.graphics.getDeltaTime() * entity.getSpeed();
		if (entity.moveX(amount)) return true;
		return false;
	}
	
	private boolean moveLeft() {
		float amount = 0 - Gdx.graphics.getDeltaTime() * entity.getSpeed();
		if (entity.moveX(amount)) return true;
		return false;
	}
}

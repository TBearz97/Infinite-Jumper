package inf112.skeleton.app;

import com.badlogic.gdx.Gdx;

import inf112.skeleton.app.Entity.STATE;


public class PlayerController {
	private PlayableEntity entity;
	private int JUMP;
	private int LEFT;
	private int RIGHT;
	private int lastDirectionalKeyPress;
	
	
	public PlayerController(PlayableEntity entity, int JUMP, int LEFT, int RIGHT) {
		this.entity = entity;
		this.JUMP = JUMP;
		this.LEFT = LEFT;
		this.RIGHT = RIGHT;
	}
	
	public void receiveControllerInput() {
		if (Gdx.input.isKeyJustPressed(JUMP) && jump()) {
			if (lastDirectionalKeyPress == LEFT)
				entity.setState(STATE.JUMPLEFT);
			else
				entity.setState(STATE.JUMPRIGHT);
		}
		
		if (Gdx.input.isKeyPressed(LEFT) && moveLeft()) {
			if (entity.isGrounded())
				entity.setState(STATE.MOVELEFT);
			else
				entity.setState(STATE.JUMPLEFT);
			lastDirectionalKeyPress = LEFT;
		}
		
		else if (Gdx.input.isKeyPressed(RIGHT) && moveRight()) {
			if (entity.isGrounded())
				entity.setState(STATE.MOVERIGHT);
			else
				entity.setState(STATE.JUMPRIGHT);
			lastDirectionalKeyPress = RIGHT;
		}
		
		else if (entity.isGrounded()) {
			if (lastDirectionalKeyPress == LEFT)
				entity.setState(STATE.IDLELEFT);
			else
				entity.setState(STATE.IDLERIGHT);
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

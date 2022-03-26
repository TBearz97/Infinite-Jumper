package entities;

import com.badlogic.gdx.Gdx;

import entities.Entity.STATE;


public class PlayerController {
	private MovableEntity entity;
	private int JUMP;
	private int LEFT;
	private int RIGHT;
	private int lastDirectionalKeyPress;


	public PlayerController(MovableEntity entity, int JUMP, int LEFT, int RIGHT) {
		this.entity = entity;
		this.JUMP = JUMP;
		this.LEFT = LEFT;
		this.RIGHT = RIGHT;
	}

	public void receiveControllerInput() {
		if (Gdx.input.isKeyJustPressed(JUMP) && entity.jump()) {
			if (lastDirectionalKeyPress == LEFT)
				entity.setState(STATE.JUMPLEFT);
			else
				entity.setState(STATE.JUMPRIGHT);
		}

		if (Gdx.input.isKeyPressed(LEFT) && entity.moveLeft()) {
			if (entity.isGrounded())
				entity.setState(STATE.MOVELEFT);
			else
				entity.setState(STATE.JUMPLEFT);
			lastDirectionalKeyPress = LEFT;
		}

		else if (Gdx.input.isKeyPressed(RIGHT) && entity.moveRight()) {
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
}

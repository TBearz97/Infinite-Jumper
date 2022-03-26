package entities;

import com.badlogic.gdx.Gdx;

import entities.Entity.STATE;


public class PlayerController {
	private Character character;
	private int JUMP;
	private int LEFT;
	private int RIGHT;
	private int lastDirectionalKeyPress;


	public PlayerController(Character character, int JUMP, int LEFT, int RIGHT) {
		this.character = character;
		this.JUMP = JUMP;
		this.LEFT = LEFT;
		this.RIGHT = RIGHT;
	}

	public void receiveControllerInput() {
		if (Gdx.input.isKeyJustPressed(JUMP) && jump()) {
			if (lastDirectionalKeyPress == LEFT)
				character.setState(STATE.JUMPLEFT);
			else
				character.setState(STATE.JUMPRIGHT);
		}

		if (Gdx.input.isKeyPressed(LEFT) && moveLeft()) {
			if (character.isGrounded())
				character.setState(STATE.MOVELEFT);
			else
				character.setState(STATE.JUMPLEFT);
			lastDirectionalKeyPress = LEFT;
		}

		else if (Gdx.input.isKeyPressed(RIGHT) && moveRight()) {
			if (character.isGrounded())
				character.setState(STATE.MOVERIGHT);
			else
				character.setState(STATE.JUMPRIGHT);
			lastDirectionalKeyPress = RIGHT;
		}

		else if (character.isGrounded()) {
			if (lastDirectionalKeyPress == LEFT)
				character.setState(STATE.IDLELEFT);
			else
				character.setState(STATE.IDLERIGHT);
		}
	}

	private boolean jump() {
		if (character.isGrounded()) {
			character.update(Gdx.graphics.getDeltaTime(), character.getJumpVelocity());
			return true;
		}
		return false;
	}


	private boolean moveRight() {
		float amount = Gdx.graphics.getDeltaTime() * character.getSpeed();
		if (character.moveX(amount)) return true;
		return false;
	}

	private boolean moveLeft() {
		float amount = 0 - Gdx.graphics.getDeltaTime() * character.getSpeed();
		if (character.moveX(amount)) return true;
		return false;
	}
}

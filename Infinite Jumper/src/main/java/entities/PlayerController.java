package entities;

import com.badlogic.gdx.Gdx;


public class PlayerController {
	private MovableEntity entity;
	private int JUMP;
	private int LEFT;
	private int RIGHT;

	public PlayerController(MovableEntity entity, int JUMP, int LEFT, int RIGHT) {
		this.entity = entity;
		this.JUMP = JUMP;
		this.LEFT = LEFT;
		this.RIGHT = RIGHT;
	}

	public void receiveControllerInput() {
		if (Gdx.input.isKeyJustPressed(JUMP))
			entity.jump();
		
		else if (Gdx.input.isKeyPressed(LEFT)) {
			float amount = 0 - Gdx.graphics.getDeltaTime() * entity.getSpeed();
			if (entity.moveX(amount))
				entity.moveRight = false;
		}

		else if (Gdx.input.isKeyPressed(RIGHT)) {
			float amount = Gdx.graphics.getDeltaTime() * entity.getSpeed();
			if (entity.moveX(amount))
				entity.moveRight = true;
		}
	}
	
	public boolean directionalInput() {
		return Gdx.input.isKeyPressed(LEFT) || Gdx.input.isKeyPressed(RIGHT);
	}
}

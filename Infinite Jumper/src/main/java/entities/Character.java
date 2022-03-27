package entities;


import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import map.GameMap;
import utility.AnimationHandler;

public class Character extends MovableEntity {
	private AnimationHandler animationHandler;
	private boolean passThrough = false;
	private PlayerController controller;


	public Character(float x, float y, GameMap map, float jumpVelocity, int SPEED, int JUMP, int LEFT, int RIGHT) {
		super(x, y, EntityType.Character, map, jumpVelocity, SPEED);
		controller = new PlayerController(this, JUMP, LEFT, RIGHT);
		setState(STATE.IDLE);
		animationHandler = new AnimationHandler(this, 0.15f);
	}

	@Override
	public void render(SpriteBatch batch) {
		updateState();
		controller.receiveControllerInput();
		animationHandler.updateAnimation();
		super.render(batch);
	}

	@Override
	protected boolean moveY(float amount) {
		float newY = pos.y + amount;
		if (allowPassThrough(newY)) {
			pos.y = newY;
			grounded = false;
			passThrough = true;
			return true;
		}
		else {
			passThrough = false;
			return super.moveY(amount);
		}
	}

	@Override
	protected boolean moveX(float amount) {
		if (passThrough) {
			pos.x = pos.x + amount;
			return true;
		}
		return super.moveX(amount);
	}

	private boolean allowPassThrough(float newY) {
		if ((newY > pos.y) || (passThrough && map.getCollision().collisionCheck(this, pos.x, newY)))
			return true;
		return false;
	}
	

	private void updateState() {
		if (isGrounded()) {
			if (controller.directionalInput())
				setState(STATE.RUN);
			else
				setState(STATE.IDLE);
		}
		else if (velocityY > 60)
			setState(STATE.ASCEND);
		else
			setState(STATE.DESCEND);
	}
}

package entities;

import java.util.HashSet;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import map.GameMap;
import utility.AnimationHandler;
import utility.CollisionRect;

public class Character extends MovableEntity {
	private AnimationHandler animationHandler;
	private PlayerController controller;
	private boolean passThrough = false;
	private HashSet<GoldCoin> collectedCoins = new HashSet<>();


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
	public boolean moveY(float amount) {
		float newY = pos.y + amount;
		updateCollidingEntities(posX(), newY);
		if (passThrough) {
			pos.y = newY;
			grounded = false;
			return true;
		}
		else {
			return super.moveY(amount);
		}
	}

	@Override
	public boolean moveX(float amount) {
		float newX = pos.x + amount;
		updateCollidingEntities(newX, posY());
		if (passThrough) {
			pos.x = pos.x + amount;
			return true;
		}
		else
			return super.moveX(amount);
	}

	private void updateCollidingEntities(float newX, float newY) {
		CollisionRect futureHitbox = new CollisionRect(newX, newY, getWidth(), getHeight());
		for (Entity e : map.getEntities()) {
			if (e != this && e.collidesWith(futureHitbox)) {
				interactWithEntity(e);
			}
		}
	}
	
	private void interactWithEntity(Entity e) {
	if (e instanceof Platform) {
		if (getState() != STATE.ASCEND && posY() >= e.posY() + e.getHeight()) 
			passThrough = false;
		else
			passThrough = true;
		}
	
	else if (e instanceof GoldCoin) { //placeholder
		collectedCoins.add((GoldCoin) e);
		System.out.println("Player has " + collectedCoins.size() + " coins");
		map.removeEntity(e);
		}
	
	else if (e instanceof Bug) { //placeholder
		map.removeEntity(this); 
		map.restart();
		}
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

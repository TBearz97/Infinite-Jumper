package entities;


import com.badlogic.gdx.Gdx;

import map.GameMap;
import utility.GameTick;

public abstract class MovableEntity extends Entity {
	private GameTick gameTick = new GameTick();
	protected float velocityY = 0;
	public final int SPEED;
	private float jumpVelocity;


	public MovableEntity(float x, float y, EntityType type, GameMap map, float jumpVelocity, int SPEED) {
		super(x, y, type, map);
		this.SPEED = SPEED;
		this.jumpVelocity = jumpVelocity;
	}


	/**
	 * Updates the velocity of the entity in the Y direction over time interval deltaTime and given a gravity value.
	 * Higher gravity value gives higher Y velocity and vice versa
	 *
	 * Does only increase velocity if allowed to do so (e.g. does not collide with anything)
	 * @param deltaTime
	 * @param gravity
	 */
	public void update(float deltaTime, float gravity) {
		if (!gameTick.tickConcluded(deltaTime)) return;
		if (gravity > 0)
			gravity = gameTick.adjustForRefreshRate(gravity);

		velocityY += gravity * gameTick.getPhysicsTimeStep() * getWeight();
		float amount = velocityY * gameTick.getPhysicsTimeStep();
		moveY(amount);
	}


	/**
	 * Changes the entity's position on the x axis by @param amount. Returns true if successful
	 * (did not collide with something), false otherwise.
	 * @param amount
	 * @return
	 */
	protected boolean moveX(float amount) {
		float newX=pos.x+amount;
		if(!map.getCollision().collisionCheck(this, newX, posY())) {
			this.pos.x=newX;
			return true;
		}
		return false;
	}

	/**
	 * Changes the entity's position on the y axis by @param amount, and assigns the
	 *  alters the necessary control variables. Returns true if successful (did not
	 *  collide with something), false otherwise.
	 * @param amount
	 * @return
	 */
	protected boolean moveY(float amount) {
		float newY = pos.y + amount;
		if(map.getCollision().collisionCheck(this, posX(), newY)) {
			if(velocityY < 0) {
				pos.y = (float) Math.floor(pos.y);
				grounded = true;
			}
			velocityY = 0;
			return false;
		}
		pos.y = newY;
		grounded = false;
		return true;
	}
	
	protected boolean jump() {
		if (isGrounded()) {
			update(Gdx.graphics.getDeltaTime(), jumpVelocity);
			return true;
		}
		return false;
	}


	protected boolean moveRight() {
		float amount = Gdx.graphics.getDeltaTime() * SPEED;
		if (moveX(amount)) return true;
		return false;
	}

	protected boolean moveLeft() {
		float amount = 0 - Gdx.graphics.getDeltaTime() * SPEED;
		if (moveX(amount)) return true;
		return false;
	}

}

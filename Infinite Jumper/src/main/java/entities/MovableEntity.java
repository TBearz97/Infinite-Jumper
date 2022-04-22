package entities;


import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;

import com.badlogic.gdx.Gdx;
import gui.D2game;
import map.GameMap;
import utility.CollisionRect;

public abstract class MovableEntity extends Entity {
	protected float velocityY = 0;
	private int SPEED;
	private float jumpVelocity;
	protected boolean moveRight = true;
	private float physicsTimeStep = 1.0f / 60;

	public MovableEntity(float x, float y, EntityType type, GameMap map, float jumpVelocity, int SPEED) {
		super(x, y, type, map);
		this.SPEED = SPEED;
		this.jumpVelocity = jumpVelocity;
	}
	
//	/**
//	 * Dictates how this MovableEntity should behave when its position overlaps another entity
//	 * @param e
//	 */
//	protected abstract void interact(Entity e);
	

	protected abstract void interact(List<Entity> list);

	/**
	 * Updates the velocity of the entity in the Y direction over time interval deltaTime and given a gravity value.
	 * Higher gravity value gives higher Y velocity and vice versa
	 *
	 * Does only increase velocity if allowed to do so (e.g. does not collide with anything)
	 * @param deltaTime
	 * @param gravity
	 */
	public void update(float deltaTime, float gravity) {
		velocityY += gravity *  getWeight() * physicsTimeStep;
		float amount = velocityY * physicsTimeStep;
		moveY(amount);
	}


	/**
	 * Changes the entity's position on the x axis by @param amount. Returns true if successful
	 * (did not collide with something), false otherwise.
	 * @param amount
	 * @return
	 */
	protected boolean moveX(float amount) {
		float newX = pos.x + amount;
		if(!collisionAtNewPos(newX, posY())) {
			pos.x = newX;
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
		if(collisionAtNewPos(posX(), newY)) {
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
	
	public boolean movingRight() {
		return moveRight;
	}
	
	public int getSpeed() {
		return SPEED;
	}
	
	public void setSpeed(int speed) {
		this.SPEED = speed;
	}
	
	/**
	 * Loops across all entities on map and sees if this entity's new position would collide with anything.
	 * If it does collide, the method "interacts" with the entity at the new position, and returns true if said entity was collidable
	 */
	protected boolean collisionAtNewPos(float posX, float posY) {
		CollisionRect futureHitbox = new CollisionRect(posX, posY, getWidth(), getHeight());
		boolean collides = false;
		List<Entity> inContact = new LinkedList<>();
		for (Entity ent : map.getEntities()) {
			if (ent != this && ent.collidesWith(futureHitbox)) {
				inContact.add(ent);
				if (canCollide(ent))
					collides = true;
			}
		}
		interact(inContact);
		return collides;
	}
	
	protected boolean canCollide(Entity ent) {
		if (ent.isCollidable() && isCollidable()) return true;
		return false;
	}
	
	public float getJumpVelocity () {
		return jumpVelocity;
	}


}

package inf112.skeleton.app;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;

public abstract class Entity {

	protected Vector2 pos;
	protected EntityType type;
	protected float velocityY = 0;
	protected GameMap  map;
	protected boolean grounded= false;
	private GameTick gameTick = new GameTick();
	

	public Entity(float x, float y, EntityType type, GameMap map) {
		this.pos= new Vector2(x,y);
		this.type=type;
		this.map=map;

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

		System.out.println(pos.y);
		float newY=pos.y;
		this.velocityY+=gravity * gameTick.getPhysicsTimeStep() * getWeight();
		newY+=this.velocityY *gameTick.getPhysicsTimeStep();
		if(map.doesRectCollideWithMap(pos.x, newY, getWidth(), getHeight())) {
			if(velocityY<0) {
				this.pos.y=(float) Math.floor(pos.y);
				grounded=true;

			}
			this.velocityY=0;
		}else {
			this.pos.y= newY;
			grounded= false;
		}
	}
	public abstract void render(SpriteBatch batch);
	
	

	
	/**
	 * Changes the entity's position on the x axis by @param amount. Returns true if successful 
	 * (did not collide with something), false otherwise.
	 * @param amount
	 * @return
	 */
	protected boolean moveX(float amount) {
		float newX=pos.x+amount;
		if(!map.doesRectCollideWithMap(newX, pos.y,getWidth(),getHeight())) {
			this.pos.x=newX;
			return true;
		}
		return false;
	}
	
	/**
	 * Helper-method which checks if a position with a new Y coordinate is legal
	 * @param y
	 * @return
	 */
	protected boolean tryNewY(float y) {
		if(!map.doesRectCollideWithMap(pos.x, y,getWidth(),getHeight())) {
			return true;
		}
		else return false;
	}
	
	/**
	 * Changes the entity's position on the y axis by @param amount. Returns true if successful 
	 * (did not collide with something), false otherwise.
	 * @param amount
	 * @return
	 */
	protected boolean moveY(float amount) {
		float newY=pos.y+amount;
		if(!map.doesRectCollideWithMap(pos.x, newY,getWidth(),getHeight())) {
			this.pos.y=newY;
			return true;
		}
		return false;
	}


	public Vector2 getPos() {
		return pos;
	}
	public EntityType getType() {
		return type;
	}
	public float getX() {
		return pos.x;
	}
	public float posY() {
		return pos.y;
	}
	public boolean isGrounded() {
		return grounded;
	}
	public int getWidth() {
		return type.getWidth();
	}
	public int getHeight() {
		return type.getHeight();
	}
	public float getWeight() {
		return type.getWeight();
	}
	


}

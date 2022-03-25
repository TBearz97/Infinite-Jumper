package entities;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;

import map.GameMap;


public abstract class Entity {

	protected Vector2 pos;
	protected EntityType type;
	protected GameMap  map;
	protected boolean grounded = false;
	protected Sprite image;
	protected STATE state = STATE.STATIC;
	protected boolean collidable = true;
	protected boolean dead = false;
	public enum STATE {
		STATIC,
		MOVERIGHT,
		MOVELEFT,
		JUMPRIGHT,
		JUMPLEFT,
		IDLERIGHT,
		IDLELEFT
	}

	public Entity(float x, float y, EntityType type, GameMap map) {
		this.pos= new Vector2(x,y);
		this.type=type;
		this.map=map;
	}

	public void render(SpriteBatch batch) {
		batch.draw(image, posX(), posY(), getWidth(), getHeight());
	}

	protected void setImage(Sprite image) {
		this.image = image;
	}

	public void setState(STATE state) {
		this.state = state;
	}

	public STATE getState() {
		return state;
	}
	
	public STATE getAbsoluteState() {
		if (state == STATE.MOVELEFT) return STATE.MOVERIGHT;
		if (state == STATE.IDLELEFT) return STATE.IDLERIGHT;
		if (state == STATE.JUMPLEFT) return STATE.JUMPRIGHT;
		return state;
	}

	public Vector2 getPos() {
		return pos;
	}

	public EntityType getType() {
		return type;
	}

	public float posX() {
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

	public boolean isCollidable() {
		return collidable;
	}


	/**
	 * Construct a detectable hitbox for the entity given an entity position
	 * Does not use the entity's current x/y pos because it is used to check
	 * whether a new position would collide with anything
	 * @param x
	 * @param y
	 * @return
	 */
	public CollisionRect getHitbox(float x, float y) {
		return new CollisionRect(x, y, getWidth(), getHeight());
	}

}

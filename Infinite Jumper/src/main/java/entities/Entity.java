package entities;

import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;

import map.GameMap;
import utility.AnimationHandler;
import utility.CollisionRect;


public abstract class Entity {

	protected Vector2 pos;
	private EntityType type;
	protected GameMap  map;
	protected boolean grounded = false;
	protected Sprite sprite;
	protected STATE state = STATE.STATIC;
	protected boolean collidable = true;
	private int width, height;
	private float weight;
	protected AnimationHandler animHandler;
	
	public enum STATE {
		STATIC,
		RUN,
		ASCEND,
		IDLE,
		DESCEND,
		DIE
	}

	public Entity(float x, float y, EntityType type, GameMap map) {
		this.pos= new Vector2(x,y);
		this.type=type;
		this.map=map;
		this.width = type.getWidth();
		this.height = type.getHeight();
		this.weight = type.getWeight();
		animHandler = new AnimationHandler(this);
		setSprite(animHandler.getSprite());
	}
	
	public Entity(float x, float y, int width, int height) {
		this.pos= new Vector2(x,y);
		this.width = width;
		this.height = height;
	}

	/**
	 * Game loop - runs every frame
	 * @param batch
	 */
	public void render(SpriteBatch batch) {
		animHandler.updateAnimation();
		setSprite(animHandler.getSprite());
		draw(batch);
	}
	
	/**
	 * Draws the entity on screen
	 */
	protected void draw(SpriteBatch batch) {
		float widthOffset = (sprite.getWidth() - getWidth()) / 2;
		float heightOffset = (sprite.getHeight() - getHeight()) / 2;
		batch.draw(sprite, posX()-widthOffset, posY()-heightOffset, sprite.getWidth(), sprite.getHeight());
	}
		

	public void setSprite(Sprite sprite) {
		this.sprite = sprite;
	}

	public void setState(STATE state) {
		this.state = state;
	}

	public STATE getState() {
		return state;
	}

	public float posX() {
		return pos.x;
	}

	public float posY() {
		return pos.y;
	}
	
	public void setPos(float x, float y) {
		pos.x = x;
		pos.y = y;
	}

	public boolean isGrounded() {
		return grounded;
	}
	
	public int getWidth() {
		return width;
	}
	
	protected void setWidth(int width) {
		this.width = width;
	}

	public int getHeight() {
		return height;
	}
	
	public void setWeight(float weight) {
		this.weight = weight;
	}

	public float getWeight() {
		return weight;
	}

	public boolean isCollidable() {
		return collidable;
	}
	
	public CollisionRect getHitbox() {
		return new CollisionRect(this);
	}
	
	public boolean collidesWith(CollisionRect hitbox) {
		if (getHitbox().collidesWith(hitbox)) return true;
		return false;
	}
	
	public boolean collidesWith(Entity entity) {
		if (entity == this) return false;
		return collidesWith(entity.getHitbox());
	}

	public EntityType getType() {
		return type;
	}
	
	public String typeToString() {
		return type.toString();
	}
}

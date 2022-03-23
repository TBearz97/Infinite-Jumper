package inf112.skeleton.app;

import java.util.ArrayList;
import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public abstract class GameMap implements ApplicationListener {
	
	private float gravity = -9.8f;
	protected ArrayList<Entity>entities;
	private int playerSpeed = 100;
	private int playerJumpVelocity = 380;
	protected Collision collision;
	
	public GameMap() {
		entities = new ArrayList<Entity>();
		entities.add(new Bug(300,272, this));
		entities.add(new PlayableCharacter(250, 100, this, playerJumpVelocity, playerSpeed, Keys.UP, Keys.LEFT, Keys.RIGHT));
		entities.add(new GoldCoin(300,350,this));
		entities.add(new GoldCoin(700,450,this));

		if (GUI.MultiPlayer){
			entities.add(new PlayableCharacter(400, 272, this, playerJumpVelocity, playerSpeed, Keys.W, Keys.A, Keys.D));
		}
	}
	
	public void render (OrthographicCamera camera, SpriteBatch batch) {
		for(Entity entity:entities) 
			entity.render(batch);
	}
	
	public void update (float delta) {
		for(Entity entity:entities) {
			if (entity instanceof MovableEntity) 
				((MovableEntity) entity).update(delta, gravity);
		}
	}
	
	public abstract void dispose ();
	
	public abstract Collision getCollision();
	
	public TileType getTileByLocation(int layer, float x, float y) {
		return this.getTileTypeByCordinate(layer, (int) (x/ TileType.TILE_SIZE), (int) (y / TileType.TILE_SIZE));
	}
	
	public abstract TileType getTileTypeByCordinate(int layer, int col, int row);
	
	
	// checks each tile in a grid if that tile is collidable or not
	public boolean doesRectCollideWithMap(float x, float y, int width, int height) {
		if (x < 0 || y < 0 || x + width > getPixelWidth() || y + height > getPixelHeight())
			return true;
		for (int row=(int)(y/TileType.TILE_SIZE);row<Math.ceil((y+height)/TileType.TILE_SIZE); row++){
			for(int col=(int)(x/TileType.TILE_SIZE); col < Math.ceil((x+width)/TileType.TILE_SIZE); col++){
				for(int layer =0; layer < getLayers(); layer++) {
					TileType type= getTileTypeByCordinate(layer,col,row);
					if(type!=null && type.isCollidable())
						return true;
				}
			}
		}
		return false;
}



	
	public abstract int getWidth();
	public abstract int getHeight();
	public abstract int getLayers();
	
	public int getPixelWidth() {
		return this.getWidth() * TileType.TILE_SIZE;
		
	}
	public int getPixelHeight() {
		return this.getHeight() * TileType.TILE_SIZE;
		
	}
	
	public float getGravity() {
		return gravity;
	}
	
	
}

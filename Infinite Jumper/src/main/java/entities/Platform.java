package entities;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import map.GameMap;

public class Platform  extends Entity{
	private Texture img = new Texture("res/InfiniteMap/platform.png");
	private float posX, posY;
	private int width = 64;
	private int height = 16;
	private boolean collidable = true;

	public Platform(float x, float y, GameMap map){
		super(x, y, EntityType.Platform, map);
		setImage(new Texture("res/InfiniteMap/platform.png"));
		this.posX = x;
		this.posY = y;
		this.collidable = true;
	}
	
	public float posY() {
		return posY;
	}
	
	public float posX() {
		return posX;
	}
	
	public int getWidth() {
		return width;
	}
	
	public int getHeigth() {
		return height;
	}

	public boolean isCollidable() {
		return collidable ;
	}

	@Override
	public void render(SpriteBatch batch) {
		batch.draw(img, posX(), posY(), getWidth(), getHeight());
	}

	@Override
	public void updateAnimation() {
		// TODO Auto-generated method stub
	}
}

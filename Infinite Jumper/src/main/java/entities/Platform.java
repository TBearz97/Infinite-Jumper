package entities;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Platform {
	private Texture img = new Texture("res/InfiniteMap/platform.png");
	private float posX, posY;
	private float width = 64;
	private float height = 16;
	private boolean collidable = true;
	
	public Platform(float x, float y){
		this.posX = x;
		this.posY = y;
	}
	
	public float posY() {
		return posY;
	}
	
	public float posX() {
		return posX;
	}
	
	public float getWidth() {
		return width;
	}
	
	public float getHeigth() {
		return height;
	}
	
	public void setposY(float y) {
		posY = y;
	}
	
	public void draw(SpriteBatch batch) {
		batch.draw(img, posX, posY, width, height);
	}

	public boolean isCollidable() {
		return collidable ;
	}
	
	public void destroy() {
		
	}
}

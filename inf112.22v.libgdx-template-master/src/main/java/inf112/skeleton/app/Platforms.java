package inf112.skeleton.app;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Platforms {
	Texture img = new Texture("res/InfiniteMap/platform.png");
	float posX;
	float posY;
	float scaleX = 64;
	float scaleY = 16;
	int mod;
	int id;
	boolean collidable;
	String name;
	SpriteBatch batch;
	
	public Platforms(SpriteBatch batch, float x, int mod){
		this.batch = batch;
		this.id = 2;
		this.collidable = true;
		this.name = "Platform";
		this.mod = mod;
	}

	public int getId() {
		return id;
	}
	
	public boolean isCollidable() {
		return collidable;
	}
	
	public String getName() {
		return name;
	}
	
	public float getposY() {
		return posY;
	}
	
	public void setposY(float y) {
		posY = y;
	}
	
	public void draw() {
		batch.draw(img, posX, posY, scaleX, scaleY);
	}
}

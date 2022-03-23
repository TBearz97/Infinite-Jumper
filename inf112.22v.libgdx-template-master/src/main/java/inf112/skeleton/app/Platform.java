package inf112.skeleton.app;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Platform {
	private Texture img = new Texture("res/InfiniteMap/platform.png");
	private float posX;
	private float posY;
	private float scaleX = 64;
	private float scaleY = 16;
	private int mod;
	private int id;
	private boolean collidable;
	private String name;
	
	public Platform(float x, float y, int mod){
		this.posX = x;
		this.posY = y;
		this.mod = mod;
		this.id = 2;
		this.collidable = true;
		this.name = "Platform";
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
	
	public float posY() {
		return posY;
	}
	
	public float posX() {
		return posX;
	}
	
	public float scaleX() {
		return scaleX;
	}
	
	public float scaleY() {
		return scaleY;
	}
	
	public void setposY(float y) {
		posY = y + mod;
	}
	
	public void draw(SpriteBatch batch) {
		batch.draw(img, posX, posY, scaleX, scaleY);
	}
}

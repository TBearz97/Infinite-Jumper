package inf112.skeleton.app;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Platforms {
	Texture img = new Texture("res/InfiniteMap/platform.png");
	float scaleX = 64;
	float scaleY = 16;
	int id;
	boolean collidable;
	String name;
	
	public Platforms(SpriteBatch batch, float x, float y){
		batch.draw(img, x, y, scaleX, scaleY);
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
}

package entities;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import map.GameMap;

public class Platform extends Entity {
	private int mod;
	private int id;
	private String name;
	
	public Platform(float x, float y, int mod, GameMap map){
		super(x, y, EntityType.Platform, map);
		setImage(new Texture("res/InfiniteMap/platform.png"));
		pos.x = x;
		pos.y = y;
		this.mod = mod;
		this.id = 2;
		this.collidable = true;
		this.name = "Platform";
	}

	public int getId() {
		return id;
	}
	
	public String getName() {
		return name;
	}
	
	public void setposY(float y) {
		pos.y = y + mod;
	}

	@Override
	public void render(SpriteBatch batch) {
		batch.draw(image, posX(), posY(), getWidth(), getHeight());
	}

	@Override
	public void updateAnimation() {
		// TODO Auto-generated method stub
	}
}

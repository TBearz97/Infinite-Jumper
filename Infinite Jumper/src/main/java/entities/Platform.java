package entities;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;

import map.GameMap;

public class Platform extends Entity {

	public Platform(float x, float y, GameMap map){
		super(x, y, EntityType.Platform, map);
		setImage(new Sprite(new Texture("res/InfiniteMap/platform.png")));
	}


}

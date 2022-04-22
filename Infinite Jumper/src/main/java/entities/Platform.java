package entities;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import map.GameMap;
import utility.TileBuilder;

public class Platform extends Entity {
	private Texture left = new Texture("InfiniteMap/tileLeft.png");
	private Texture middle = new Texture("InfiniteMap/tileMiddle.png");
	private Texture right = new Texture("InfiniteMap/tileRight.png");
	TileBuilder tileBuilder = new TileBuilder();
	private final static int tileSize = 16;
	
	
	/**
	 * Constructor for standard platform of 16x64 units (or 4 "tiles" in width")
	 */
	public Platform(float x, float y, GameMap map) {
		super(x, y, EntityType.Platform, map);
		Texture plat = tileBuilder.makeTextureFromTiles(left, middle, right, 4);
		setSprite(new Sprite(plat));
	}
	
	/**
	 * Constructor for platform of any given size given a number of tiles to fill (final size is 16 by 16*numTiles)
	 */
	public Platform(float x, float y, GameMap map, int numTiles) {
		super(x, y, EntityType.Platform, map);
		setWidth(tileSize*numTiles);
		Texture plat = tileBuilder.makeTextureFromTiles(left, middle, right, numTiles);
		setSprite(new Sprite(plat));
	}
	
	@Override
	public void render(SpriteBatch batch) {
		float widthOffset = (sprite.getWidth() - getWidth()) / 2;
		float heightOffset = (sprite.getHeight() - getHeight()) / 2;
		batch.draw(sprite, posX()-widthOffset, posY()-heightOffset, sprite.getWidth(), sprite.getHeight());
	}

}

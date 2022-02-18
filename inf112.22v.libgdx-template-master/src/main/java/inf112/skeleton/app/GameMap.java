package inf112.skeleton.app;

import com.badlogic.gdx.Files.FileType;
import com.badlogic.gdx.graphics.OrthographicCamera;

public abstract class GameMap {
	
	public abstract void render (OrthographicCamera camera);
	public abstract void update (float delta);
	public abstract void dispose ();
	
	public TileType getTileByLocation(int layer, float x, float y) {
		return this.getTileTypeByCordinate(layer, (int) (x/ TileType.TILE_SIZE), (int) (y / TileType.TILE_SIZE));
	}
	
	public abstract TileType getTileTypeByCordinate(int layer, int col, int row);
	
	public abstract int getWidth();
	public abstract int getHeight();
	public abstract int getLayers();
}

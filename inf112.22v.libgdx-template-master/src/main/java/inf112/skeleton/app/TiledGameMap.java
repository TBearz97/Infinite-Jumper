package inf112.skeleton.app;

import java.util.ArrayList;
import java.util.List;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapTile;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer.Cell;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;

public class TiledGameMap extends GameMap {
	
	TiledMap tiledMap;
	OrthogonalTiledMapRenderer tiledMapRenderer;
	float maxSpawn;
	float minSpawn;
	Texture test = new Texture("res/InfiniteMap/platform.png");
	float posX = 256;
	float posY = 256;
	float scaleX = 64;
	float scaleY = 16;
	float spawnPoint = 250;
	boolean madeList = false;
	List<Platform> list = new ArrayList<Platform>();
	
	public TiledGameMap () {
		tiledMap = new TmxMapLoader().load("res/InfiniteMap/TestMap.tmx");
		tiledMapRenderer = new OrthogonalTiledMapRenderer(tiledMap);
		Platform one = new Platform(posX - 16 * 12, posY, -16 * 12);
		Platform two = new Platform(posX - 16 * 6, posY, -16 * 7);
		Platform three = new Platform(posX + 16 * 7, posY, 16 * 5);
		Platform four = new Platform(posX, 256, 0);
		Platform five = new Platform(130, 100, 0); // Platform som spawner rett under spilleren
		Platform six =new Platform(250, 80, 0); // Random platform til venstre for spilleren
		list.add(one);
		list.add(two);
		list.add(three);
		list.add(four);
		list.add(five);
		list.add(six);
		collision = new Collision(list);
	}


	//sets the view point to the camera
	@Override
	public void render(OrthographicCamera camera, SpriteBatch batch) {
		tiledMapRenderer.setView(camera);
		tiledMapRenderer.render();
		
		batch.setProjectionMatrix(camera.combined);
		
		batch.begin();
		maxSpawn = camera.position.y + 300;
		minSpawn = camera.position.y - 300;
		
		for (Platform plat : list) {
			if (plat.posY() < minSpawn || plat.posY() == 256) { // Midlertidig så Torbjørns spawning fortsatt funker
				plat.setposY(maxSpawn);
			}
			plat.draw(batch);
		}
		
		
		
		super.render(camera, batch);
		batch.end();
	}

	@Override
	public void update(float delta) {
		// TODO Auto-generated method stub

	}

	@Override
	public void dispose() {
		tiledMap.dispose();

	}

	//gets coordinates as an input and returns the tiletype
	@Override
	public TileType getTileTypeByCordinate(int layer, int col, int row) {
		Cell cell = ((TiledMapTileLayer) tiledMap.getLayers().get(layer)).getCell(col, row);
		
		if (cell != null) {
			TiledMapTile tile = cell.getTile();
			if(tile != null) {
				int id = tile.getId();
				return TileType.getTileTypeById(id);
			}
		}
		return null;
	}

	@Override
	public int getWidth() {
		return ((TiledMapTileLayer) tiledMap.getLayers().get(0)).getWidth();
	}

	@Override
	public int getHeight() {

		return ((TiledMapTileLayer) tiledMap.getLayers().get(0)).getHeight();
	}

	@Override
	public int getLayers() {
		return tiledMap.getLayers().getCount();
	}


	@Override
	public void create() {
		// TODO Auto-generated method stub
		
	}


	@Override
	public void resize(int width, int height) {
		// TODO Auto-generated method stub
		
	}


	@Override
	public void render() {
		// TODO Auto-generated method stub
		
	}


	@Override
	public void pause() {
		// TODO Auto-generated method stub
		
	}


	@Override
	public void resume() {
		// TODO Auto-generated method stub
		
	}


	@Override
	public Collision getCollision() {
		return collision;
	}

}

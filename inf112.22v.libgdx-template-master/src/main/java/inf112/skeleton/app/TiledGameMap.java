package inf112.skeleton.app;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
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
	float maxSpawn = 400;
	float minSpawn = 100;
	Texture test = new Texture("res/InfiniteMap/platform.png");
	float posX = 256;
	float posY = 256;
	float scaleX = 64;
	float scaleY = 16;
	float spawnPoint = 250;
//	Random rand = new Random();
//	float spawnPoint = rand.nextInt((int)maxSpawn) + minSpawn;
//	int currList = rand.nextInt(2);
//	
//	List<List<Platforms>> platformLists = new ArrayList<List<Platforms>>();
//	List<Platforms> platforms1 = new ArrayList<Platforms>();
//	List<Platforms> platforms2 = new ArrayList<Platforms>();
//	List<Platforms> platforms3 = new ArrayList<Platforms>();
	
	public TiledGameMap () {
		tiledMap = new TmxMapLoader().load("res/InfiniteMap/TestMap.tmx");
		tiledMapRenderer = new OrthogonalTiledMapRenderer(tiledMap);
//		makeLists();
	}
	
	
//	private void makeLists() {
//		platformLists.add(platforms1);
//		platforms1.add(new Platforms(rand.nextInt(500)));
//		platforms1.add(new Platforms(rand.nextInt(500)));
//		platforms1.add(new Platforms(rand.nextInt(500)));
//		platforms1.add(new Platforms(rand.nextInt(500)));
//		
//		platformLists.add(platforms2);
//		platforms2.add(new Platforms(rand.nextInt(500)));
//		platforms2.add(new Platforms(rand.nextInt(500)));
//		platforms2.add(new Platforms(rand.nextInt(500)));
//		platforms2.add(new Platforms(rand.nextInt(500)));
//		
//		platformLists.add(platforms3);
//		platforms3.add(new Platforms(rand.nextInt(500)));
//		platforms3.add(new Platforms(rand.nextInt(500)));
//		platforms3.add(new Platforms(rand.nextInt(500)));
//		platforms3.add(new Platforms(rand.nextInt(500)));
//		
//	}


	//sets the view point to the camera
	@Override
	public void render(OrthographicCamera camera, SpriteBatch batch) {
		tiledMapRenderer.setView(camera);
		tiledMapRenderer.render();
		
		batch.setProjectionMatrix(camera.combined);
		
		batch.begin();
		maxSpawn = camera.position.y + 48;
		minSpawn = camera.position.y - 48;
		
		new Platforms(batch, posX, posY);
		
		if(posY < minSpawn) {
			posY = maxSpawn;
			System.out.println(posY);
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

}

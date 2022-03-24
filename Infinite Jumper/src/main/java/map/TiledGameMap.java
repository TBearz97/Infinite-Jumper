package map;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapTile;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer.Cell;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;

import entities.Collision;
import entities.Entity;
import entities.Platform;

public class TiledGameMap extends GameMap {
	
	TiledMap tiledMap;
	OrthogonalTiledMapRenderer tiledMapRenderer;
	float maxSpawn;
	float minSpawn;
	List<Platform> list = new ArrayList<Platform>();
	private float spawnPoint;
	Random rand = new Random();
	
	public TiledGameMap () {
		super();
		tiledMap = new TmxMapLoader().load("res/InfiniteMap/TestMap.tmx");
		tiledMapRenderer = new OrthogonalTiledMapRenderer(tiledMap);
		for (int i = 0; i < 500; i += 64) {
			Entity plat = new Platform(i, 80, this);
			entities.add(plat);
		}
		collision = new Collision(entities);
	}


	//sets the view point to the camera
	@Override
	public void render(OrthographicCamera camera, SpriteBatch batch) {
		List<Entity> removing = new ArrayList<Entity>();	
		tiledMapRenderer.setView(camera);
		tiledMapRenderer.render();
		
		maxSpawn = camera.position.y + 500;
		minSpawn = camera.position.y - 500;
		
		if (maxSpawn > spawnPoint) {
			for (int i = 0; i < rand.nextInt(3) + 1; i++) {
				entities.add(new Platform(rand.nextInt(448), spawnPoint, this));
				collision = new Collision(entities);
			}
			spawnPoint += 50;
		}
		
		batch.setProjectionMatrix(camera.combined);
		
		batch.begin();
	
		for (Entity plat : entities) {
			if (!(plat instanceof Platform)) continue;
			if (plat.posY() < minSpawn) {
				removing.add(plat);
				continue;
			}
		}

		entities.removeAll(removing);
		
		
		super.render(camera, batch);
		batch.end();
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

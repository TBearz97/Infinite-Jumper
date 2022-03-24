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
	
	Texture background = new Texture("res/InfiniteMap/Background.png");
	float maxSpawn;
	float minSpawn;
	List<Entity> list = new ArrayList<Entity>();
	private float spawnPoint;
	Random rand = new Random();
	
	public TiledGameMap () {
		for (int i = 0; i < 500; i += 64) {
			Entity plat = new Platform(i, 80, this);
			entities.add(plat);
		}
		collision = new Collision(list);
	}


	//sets the view point to the camera
	@Override
	public void render(OrthographicCamera camera, SpriteBatch batch) {
		List<Entity> removing = new ArrayList<Entity>();
		
		maxSpawn = camera.position.y + 250;
		minSpawn = camera.position.y - 250;
		
		if (maxSpawn > spawnPoint) {
			for (int i = 0; i < rand.nextInt(3) + 1; i++) {
				entities.add(new Platform(rand.nextInt(448), spawnPoint, this));
			}
			spawnPoint += 50;
		}
		
		batch.setProjectionMatrix(camera.combined);
		
		batch.begin();
		batch.draw(background, camera.position.x -250, camera.position.y - 250);
	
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

	@Override
	public TileType getTileTypeByCordinate(int layer, int col, int row) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int getWidth() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int getHeight() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int getLayers() {
		// TODO Auto-generated method stub
		return 0;
	}

}

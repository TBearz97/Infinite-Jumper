package map;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import entities.Collision;
import entities.Entity;
import entities.Platform;
import entities.PlayableCharacter;
import gui.PlatformerGame;


public class TiledGameMap extends GameMap {
	
	Texture background = new Texture("res/InfiniteMap/Background.png");
	float maxSpawn;
	float minSpawn;
	private float spawnPoint = 150;
	Random rand = new Random();
	
	
	public TiledGameMap () {
		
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
		
		maxSpawn = camera.position.y + 250;
		minSpawn = camera.position.y - 270;
		
		if (maxSpawn > spawnPoint) {
			for (int i = 0; i < rand.nextInt(3) + 1; i++) {
				entities.add(new Platform(rand.nextInt(448), spawnPoint, this));
			}
			spawnPoint += 50;
		}
		
		batch.setProjectionMatrix(camera.combined);
		
		batch.begin();
		batch.draw(background, camera.position.x -250, camera.position.y - 250);
	
		for (Entity entity : entities) {
			if (entity instanceof Platform)  {
				if (entity.posY() < minSpawn) 
					removing.add(entity);
			}
			if (entity instanceof PlayableCharacter) {
				if (entity.posY() < camera.position.y - 270) {
					removing.add(entity);
					dead = true;
					// Here we need some code to prompt a restart
				}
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

}

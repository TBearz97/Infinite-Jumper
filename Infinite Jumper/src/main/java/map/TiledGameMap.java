package map;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import enemy.Bug;
import enemy.Enemy;
import entities.Entity;
import entities.Platform;
import gui.GUI;
import powerups.GoldCoin;
import powerups.MultiplayerRespawn;
import powerups.PowerUp;
import entities.Character;

public class TiledGameMap extends GameMap {

	Texture background = new Texture("res/InfiniteMap/Background.png");
	float maxSpawn;
	float minSpawn;
	private float spawnPoint = 150;
	private int bugSpeed = 40;
	Random rand = new Random();
	Platform best;
	List<Platform> temp;
	boolean bestUsed = false;
	private HashMap<Character, Boolean> playerStatus = new HashMap<Character, Boolean>();
	private ArrayList<PowerUp> spawnables = new ArrayList<PowerUp>();
	private ArrayList<Enemy> enemies = new ArrayList<Enemy>();
	

	public TiledGameMap () {
		entities.add(new Platform(0, 80, this, 32));
		playerStatus.put(player1, true);
		if (GUI.MultiPlayer)
			playerStatus.put(player2, true);
		spawnables.add(new GoldCoin(0, 0, this));
//		spawnables.add(new MultiplayerRespawn(0, 0, this));
		enemies.add(new Bug(0, 0, this, bugSpeed));
	}


	//sets the view point to the camera
	@Override
	public void render(OrthographicCamera camera, SpriteBatch batch) {
		spawnPlatform(camera);
		
		batch.setProjectionMatrix(camera.combined);

		batch.begin();
		batch.draw(background, camera.position.x -250, camera.position.y - 250);

		for (Entity entity : entities) {
			if (entity instanceof Platform)  {
				if (entity.posY() < minSpawn)
					removeEntity(entity);
			}
			if (entity instanceof Character) {
				if (entity.posY() < camera.position.y - 270) {
					playerStatus.replace((Character) entity, true, false);
				}
			}
		}
		if (!playerAlive())
			this.restart();
		
		super.render(camera, batch);
		batch.end();
	}

	private boolean playerAlive() {
		if (playerStatus.get(player1).equals(false) && !GUI.MultiPlayer)
			return false;
		if (playerStatus.get(player1).equals(false) && playerStatus.get(player2).equals(false))
			return false;
		else
			return true;
	}

	private void spawnPlatform(OrthographicCamera camera) {
		maxSpawn = camera.position.y + 250;
		minSpawn = camera.position.y - 270;

		if (maxSpawn > spawnPoint) {
			Platform x;
			temp = new ArrayList<Platform>();
			int posX;
			for (int i = 0; i < rand.nextInt(5) + 1; i++) {
				if (!bestUsed && best != null) {
					posX = rand.nextInt(250) + (int)best.posX() - 125;
					if (posX < 0 ) {
						posX = rand.nextInt(200);
					} else if (posX > 448){
						posX = rand.nextInt(200) + 248;  
					}
					x = new Platform(posX, spawnPoint, this);
					bestUsed = true;
					best = x;
				} else {
					x = new Platform(rand.nextInt(448), spawnPoint, this);
					if (best == null) {
						best = x;
					}
				}
				for (Platform plat : temp) {
					if (plat.collidesWith(x)) {
						if (plat.posX() + plat.getWidth() > 448) {
							x = new Platform(plat.posX() - plat.getWidth(), spawnPoint, this);
						}
						x = new Platform(plat.posX() + plat.getWidth(), spawnPoint, this);
					}
				}
				if (rand.nextInt(100) > 50)
					entities.add((Entity) spawnables.get(rand.nextInt(spawnables.size())).create(x.posX() + x.getWidth()/2, x.posY() + 20));
				else if (rand.nextInt() > 50)
					entities.add((Entity) enemies.get(rand.nextInt(enemies.size())).create(x.posX() + x.getWidth()/2, x.posY() + 20));
				entities.add(x);
				temp.add(x);
			}
			bestUsed = false;
			spawnPoint += 75;
		}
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

}

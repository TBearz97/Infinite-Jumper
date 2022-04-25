package map;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import entities.Entity;
import entities.Platform;
import entities.Player;
import gui.GUI;
import gui.HUD;
import utility.Spawnable;

public class TiledGameMap extends GameMap {

	Texture background = new Texture("InfiniteMap/Background.png");
	float maxSpawn;
	float minSpawn;
	private float spawnPoint = 150;
	Random rand = new Random();
	Platform best;
	List<Platform> temp;
	boolean bestUsed = false;
	boolean test = true;
	

	public TiledGameMap (HUD hud) {
		super(hud);
		entities.add(new Platform(0, 80, this, 32));
	}


	//sets the view point to the camera
	@Override
	public void render(OrthographicCamera camera, SpriteBatch batch) {
		spawnPlatform(camera);
		
		batch.setProjectionMatrix(camera.combined);

		batch.begin();
		batch.draw(background, camera.position.x -250, camera.position.y - 250);

		for (Entity entity : entities) {
			if (entity instanceof Player) {
				if (entity.posY() < camera.position.y - 270) {
					((Player) entity).Die();
				}
			}
			else if (entity.posY() < minSpawn) {
					removeEntity(entity);
			}
		}
		if (playerAlive() == 0)
			this.restart();
		if (playerAlive() == 1 && GUI.MultiPlayer && !spawnables.contains(multRes))
			spawnables.add(multRes);
		
		super.render(camera, batch);
		batch.end();
	}

	private int playerAlive() {
		int playerAlive = 0;
		if (playerStatus.get(player1).equals(true)) {
			playerAlive += 1;
		}
		if (GUI.MultiPlayer && playerStatus.get(player2).equals(true)) {
			playerAlive += 1;
		}
		return playerAlive;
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
				spawnOnPlatform(x);
				
				entities.add(x);
				temp.add(x);
			}
			bestUsed = false;
			spawnPoint += 75;
		}
	}

	
	private void spawnOnPlatform(Platform x) {

		int totalRate = 0;
		
		if (test = true) {
			for (Spawnable ent : spawnables) {
				System.out.println("Type:" + ent + " Spawn Rate:" + ent.getSpawnRate());
			}
			test = false;
		}
		
		
		for (Spawnable ent : spawnables) {
			totalRate += ent.getSpawnRate();
		}
<<<<<<< HEAD
=======
		
//		System.out.println("Total Rate = " + totalRate);
>>>>>>> branch 'master' of git@git.app.uib.no:Torbjorn.Okland/team-5-2.git
		if (totalRate > 100)
			System.out.println("Total spawnrate is to high");
		
		if (rand.nextInt(100) > 10) {
			int rate = rand.nextInt(totalRate);
			float prevRate = 0;
			float currRate = 0;
			for (Spawnable ent : spawnables) {
				float spawnRate = (float) ent.getSpawnRate();
				currRate =totalRate * (spawnRate/100) + prevRate;
<<<<<<< HEAD
=======
//				System.out.println("PrevRate = " + prevRate + " CurrRate = " + currRate + " Test:" + ent.getSpawnRate());
>>>>>>> branch 'master' of git@git.app.uib.no:Torbjorn.Okland/team-5-2.git
				if (rate <= currRate) {
					entities.add(ent.create(x.posX() + x.getWidth()/2, x.posY() + 20));
					break;
				}
				prevRate = currRate;
			} 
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

package map;

import java.util.HashSet;
import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import entities.Bug;
import entities.Entity;
import entities.MovableEntity;
import entities.Character;
import gui.GUI;
import powerups.GoldCoin;
import powerups.MultiPlayerRespawn;


public abstract class GameMap implements ApplicationListener {

	private float gravity = -9.8f;
	protected HashSet<Entity>entities;
	private int playerSpeed = 100;
	private int playerJumpVelocity = 380;
	private int bugSpeed = 40;
	private HashSet<Entity> removing = new HashSet<>();
	protected Character player1 = new Character(250, 100, this, playerJumpVelocity, playerSpeed, Keys.UP, Keys.LEFT, Keys.RIGHT, 1);
	protected Character player2 = new Character(400, 272, this, playerJumpVelocity, playerSpeed, Keys.W, Keys.A, Keys.D, 2);

	public static boolean restart = false;

	public GameMap() {
		entities = new HashSet<>();
		entities.add(new Bug(300,272, this, bugSpeed));
		entities.add(player1);
		entities.add(new GoldCoin(300,350,this));
		entities.add(new GoldCoin(700,450,this));
		entities.add(new MultiPlayerRespawn(250, 700, this));


		if (GUI.MultiPlayer){
			entities.add(player2);
		}
	}

	public void render (OrthographicCamera camera, SpriteBatch batch) {
		entities.removeAll(removing);
		removing = new HashSet<>();
		for(Entity entity:entities)
			entity.render(batch);
	}

	public void update (float delta) {
		for(Entity entity:entities) {
			if (entity instanceof MovableEntity)
				((MovableEntity) entity).update(delta, gravity);
		}
	}
	
	public void removeEntity(Entity e) {
		removing.add(e);
	}
	
	public void restart() {
		restart = true; // PlatformerGame restarts the game if this variable is set to true
	}
	
	public HashSet<Entity> getEntities() {
		return entities;
	}
	
	public Character getOtherPlayer(int id) {
		if (id == 2)
			return player1;
		else 
			return player2;
	}
}

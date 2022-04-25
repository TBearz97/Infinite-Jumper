package map;

import java.util.ArrayList;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Random;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import enemy.Bug;

//import enemy.Flying;
//import enemy.Rock;

import enemy.Enemy;
import enemy.Flying;
import enemy.Rock;
import entities.Entity;
import entities.MovableEntity;
import entities.Player;
import gui.GUI;
import gui.HUD;
import powerups.GoldCoin;
import powerups.MultiplayerRespawn;
import powerups.PowerUp;
import powerups.Rage;
import powerups.SpawnPlatform;
import utility.Spawnable;


public abstract class GameMap implements ApplicationListener {

	private float gravity = -9.8f;
	private int playerSpeed = 100;
	private int playerJumpVelocity = 380;
	private int bugSpeed = 40;
	private int flyspeed= 60;
	private int RockSpeed=100;

	public ArrayList<Spawnable> spawnables = new ArrayList<Spawnable>();
	public HashMap<Player, Boolean> playerStatus = new HashMap<Player, Boolean>();
	public HashSet<Entity>entities;
	private HashSet<Entity> removing = new HashSet<>();
	private HashSet<Entity> adding = new HashSet<>();
	
	
	protected Player player1 = new Player(275, 100, this, playerJumpVelocity, playerSpeed, Keys.W, Keys.A, Keys.D, Keys.S, Keys.Q, Keys.E, 1);
	protected Player player2;
	public Spawnable multRes = new MultiplayerRespawn(0, 0, this);
	public Camera cam;
	
	public static boolean restart = false;

	public GameMap(HUD hud) {
		entities = new HashSet<>();
		playerStatus.put(player1, true);
		entities.add(player1);
		hud.setPlayer1(player1);
		
		if (GUI.MultiPlayer){
			player2 = new Player(225, 100, this, playerJumpVelocity, playerSpeed, Keys.UP, Keys.LEFT, Keys.RIGHT, Keys.DOWN, Keys.SHIFT_LEFT, Keys.CONTROL_LEFT, 2);
			entities.add(player2);
			playerStatus.put(player2, true);
			hud.setPlayer2(player2);
		}
		spawnables.add(new SpawnPlatform(0, 0, this));
		spawnables.add(new Rage(0, 0, this));
		spawnables.add(new GoldCoin(0, 0, this));
		spawnables.add(new Bug(0, 0, this, bugSpeed));
		spawnables.add(new Rock(0, 0, this, RockSpeed));
		spawnables.add(new Flying(0, 0, this, flyspeed));
		

	}

	public void render (OrthographicCamera camera, SpriteBatch batch) {
		cam = camera;
		entities.removeAll(removing);
		removing = new HashSet<>();
		for(Entity entity:entities)
			entity.render(batch);
		
		entities.addAll(adding);
		adding = new HashSet<>();
	}

	public void update (float delta) {
		for(Entity entity:entities) {
			if (entity instanceof MovableEntity)
				((MovableEntity) entity).update(delta, gravity);
		}
	}
	
	public void addEntity(Entity e) {
		adding.add(e);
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
	
	public Player getOtherPlayer(int id) {
		if (id == 2)
			return player1;
		else 
			return player2;
	}
	
	public Player getAPlayer () {
		Random rand = new Random();
		int x = rand.nextInt(2);
		
		if (!GUI.MultiPlayer)
			return player1;
		
		if (x == 0)
			return player1;
		else
			return player2;
	}
}

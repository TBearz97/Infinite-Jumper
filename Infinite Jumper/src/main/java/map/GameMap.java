package map;

import java.util.ArrayList;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import entities.Bug;
import entities.Collision;
import entities.Entity;
import entities.GoldCoin;
import entities.MovableEntity;
import entities.PlayableCharacter;
import gui.GUI;


public abstract class GameMap implements ApplicationListener {

	private float gravity = -9.8f;
	protected ArrayList<Entity>entities;
	private int playerSpeed = 100;
	private int playerJumpVelocity = 380;
	private int bugSpeed = 40;
	protected Collision collision;

	public static boolean dead = false;

	public GameMap() {
		entities = new ArrayList<>();
		entities.add(new Bug(300,272, this, bugSpeed));
		entities.add(new PlayableCharacter(250, 100, this, playerJumpVelocity, playerSpeed, Keys.UP, Keys.LEFT, Keys.RIGHT));
		entities.add(new GoldCoin(300,350,this));
		entities.add(new GoldCoin(700,450,this));


		if (GUI.MultiPlayer){
			entities.add(new PlayableCharacter(400, 272, this, playerJumpVelocity, playerSpeed, Keys.W, Keys.A, Keys.D));
		}
	}

	public void render (OrthographicCamera camera, SpriteBatch batch) {
		for(Entity entity:entities)
			entity.render(batch);
	}

	public void update (float delta) {
		for(Entity entity:entities) {
			if (entity instanceof MovableEntity)
				((MovableEntity) entity).update(delta, gravity);
		}
	}
	public abstract Collision getCollision();
	
	public ArrayList<Entity> getEntities() {
		return entities;
	}
}

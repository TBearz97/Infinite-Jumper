package utility;

import java.io.File;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import entities.Entity;
import entities.Entity.STATE;
import entities.EntityType;
import entities.MovableEntity;
import entities.Player;


public class AnimationHandler {
	private float timeInterval;
	private float animationElapse = 0.0f;
	private HashMap<STATE, Queue<Sprite>> animationStates = new HashMap<STATE, Queue<Sprite>>();
	private Entity entity;
	private EntityType entType;
	private Sprite sprite;
	
	public boolean dead;

	public AnimationHandler(Entity entity) {
		this.entity = entity;
		this.entType = entity.getType();
		this.timeInterval = entity.getType().getTimeInterval();
		if (entity.getType() != EntityType.Platform) 
			setupAnimation();
	}
	
	public AnimationHandler(EntityType entType) {
		this.entType = entType;
		this.timeInterval = entType.getTimeInterval();
		setupAnimation();

	}

	/**
	 * main method in the AnimationHandler class. Retrieves the entity's sprite given its state, and
	 * performs the necessary manipulations. 
	 */
	public void updateAnimation() {
		Queue<Sprite> sprites = animationStates.get(STATE.STATIC);
		if (entity != null) {
			sprites = animationStates.get(entity.getState());
		}
		
		if (timeToUpdate() && sprites.size() > 1)
			sprites = rotateQueue(sprites);
		
		Sprite s = sprites.peek();
		
		if (entity instanceof MovableEntity && ((MovableEntity)entity).movingRight() == false)
				s = flipSprite(s);
		
		sprite = s;
		
		if (entity != null && entity.getState() == STATE.DIE) {
			dieAnimation(sprites);
		}
	}


	private void dieAnimation(Queue<Sprite> sprites) {
		if (sprites.size() == 1) {
			dead = true;
		}
		sprites.poll();
	}

	/**
	 * if @param timeInterval has passed, return true
	 * @return
	 */
	private boolean timeToUpdate() {
		animationElapse += Gdx.graphics.getDeltaTime();
		if (animationElapse >= timeInterval) {
			animationElapse -= timeInterval;
			return true;
		}
		return false;
	}

	/**
	 * Rotates the queue of sprites by polling the first element and appending it at the back.
	 * @param q
	 * @return
	 */
	private Queue<Sprite> rotateQueue(Queue<Sprite> q) {
		Sprite image = q.poll();
		q.add(image);
		return q;
	}
	
	private Sprite flipSprite(Sprite s) {
		Sprite temp = new Sprite(s);
		temp.flip(true, false);
		return temp;
	}
	

	/*
	 * Finds the files for the given entity and adds it to the animationhandler
	 */
	private void setupAnimation() {
		String path = "target/classes/" + entType.toString();
		path = adjustPath(path);
		
		File dir = new File(path);
		File[] files = dir.listFiles();
		for (File file : files) {
			if (file.isDirectory()) {
				Queue<Sprite> anim = new LinkedList<>();
				for (File subFile : file.getAbsoluteFile().listFiles()) {
					if (subFile.isDirectory()) continue;
					anim.add(new Sprite(new Texture(subFile.getAbsolutePath())));
					animationStates.put(STATE.valueOf(file.getName().toUpperCase()), anim);
				}
			}
			else 
				System.out.println(entity.typeToString() + "'s art is not set up right");
		}
	}
	
	/**
	 * Adjusts the subdirectory path for character
	 * @param path
	 * @return
	 */
	private String adjustPath(String path) {
		if (entType == EntityType.Character) {
			if (entity != null && ((Player) entity).getRage())
				return path += "/_RAGE_";
			else
				return path += "/_UNRAGE_";
		}
		return path;
	}
	
	public void rageChange(Player player) {
		if (player != null)
			setupAnimation();
	}
	
	public Sprite getSprite() {
		return sprite;
	}
	
	public EntityType getType() {
		return entType;
	}
}

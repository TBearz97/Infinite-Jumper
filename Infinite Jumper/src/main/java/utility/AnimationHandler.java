package utility;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;

import entities.Entity;
import entities.Entity.STATE;
import powerups.GoldCoin;
import powerups.MultiplayerRespawn;
import entities.MovableEntity;
import entities.Player;


public class AnimationHandler {
	private float timeInterval;
	private float animationElapse = 0.0f;
	private HashMap<STATE, Queue<Sprite>> animationStates = new HashMap<STATE, Queue<Sprite>>();
	private Entity entity;
	
	public boolean dead;

	public AnimationHandler(Entity entity, float timeInterval) {
		this.entity = entity;
		this.timeInterval = timeInterval;
		setupAnimation();
		
	}


	public void updateAnimation() {
		Queue<Sprite> sprites = animationStates.get(entity.getState());
		
		
		if (timeToUpdate() && sprites.size() > 1)
			sprites = rotateQueue(sprites);
		
		Sprite s = sprites.peek();
		if (entity instanceof MovableEntity && ((MovableEntity)entity).movingRight() == false)
				s = flipSprite(s);
		
		entity.setSprite(s);
		
		if (entity.getState() == STATE.DIE) {
			dieAnimation(sprites);
		}
	}


	private void dieAnimation(Queue<Sprite> sprites) {
		if (sprites.size() == 1) {
			dead = true;
		}
		sprites.poll();
	}


	private boolean timeToUpdate() {
		animationElapse += Gdx.graphics.getDeltaTime();
		if (animationElapse >= timeInterval) {
			animationElapse -= timeInterval;
			return true;
		}
		return false;
	}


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
	
	private void setupAnimation() {
		File dir = new File("src/main/resources/" + entity.typeToString());
		
		File[] files = dir.listFiles();
		for (File file : files) {
			if (file.isDirectory()) {
				Queue<Sprite> anim = new LinkedList<>();
				for (File subFile : file.getAbsoluteFile().listFiles()) {
					anim.add(new Sprite(new Texture(subFile.getAbsolutePath())));
					animationStates.put(STATE.valueOf(file.getName().toUpperCase()), anim);
				}
			}
			else 
				System.out.println(entity.typeToString() + "'s art is not set up right");
		}
	}
		
	
	
	private void setupCharacter() {
		Queue<Sprite> run = new LinkedList<>();
		Queue<Sprite> idle = new LinkedList<>();
		Queue<Sprite> ascend = new LinkedList<>();
		Queue<Sprite> descend = new LinkedList<>();
		run.add(new Sprite(new Texture("character/characterRun0.png")));
		run.add(new Sprite(new Texture("character/characterRun1.png")));
		run.add(new Sprite(new Texture("character/characterRun2.png")));
		idle.add(new Sprite(new Texture("character/characterIdle0.png")));
		idle.add(new Sprite(new Texture("character/characterIdle1.png")));
		idle.add(new Sprite(new Texture("character/characterIdle0.png")));
		idle.add(new Sprite(new Texture("character/characterIdle2.png")));
		ascend.add(new Sprite(new Texture("character/characterJump.png")));
		descend.add(new Sprite(new Texture("character/characterFall.png")));
		animationStates.put(STATE.RUN, run);
		animationStates.put(STATE.IDLE, idle);
		animationStates.put(STATE.ASCEND, ascend);
		animationStates.put(STATE.DESCEND, descend);
		entity.setSprite(idle.peek());
	}
	
	
	private void setupGoldCoin() {
		Queue<Sprite> rotate = new LinkedList<>();
		rotate.add(new Sprite(new Texture("Coin/Coin0.png")));
		rotate.add(new Sprite(new Texture("Coin/Coin1.png")));
		rotate.add(new Sprite(new Texture("Coin/Coin2.png")));
		rotate.add(new Sprite(new Texture("Coin/Coin3.png")));
		rotate.add(new Sprite(new Texture("Coin/Coin4.png")));
		rotate.add(new Sprite(new Texture("Coin/Coin5.png")));
		animationStates.put(STATE.STATIC, rotate);
		entity.setSprite(rotate.peek());
	}
	



	private void setupRespawn() {
		Queue<Sprite> rotate = new LinkedList<>();
		rotate.add(new Sprite(new Texture("MultiplayerRespawn/Green Plus1.png")));
		rotate.add(new Sprite(new Texture("MultiplayerRespawn/Green Plus2.png")));
		rotate.add(new Sprite(new Texture("MultiplayerRespawn/Green Plus3.png")));
		rotate.add(new Sprite(new Texture("MultiplayerRespawn/Green Plus4.png")));
		rotate.add(new Sprite(new Texture("MultiplayerRespawn/Green Plus5.png")));
		animationStates.put(STATE.STATIC, rotate);
		entity.setSprite(rotate.peek());
	}
}

package utility;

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
import entities.Character;


public class AnimationHandler {
	private float timeInterval;
	private float animationElapse = 0.0f;
	private HashMap<STATE, Queue<Sprite>> animationStates = new HashMap<STATE, Queue<Sprite>>();
	private Entity entity;

	public AnimationHandler(Entity entity, float timeInterval) {
		this.entity = entity;
		this.timeInterval = timeInterval;
		if (entity instanceof Character) setupCharacter();
		else if (entity instanceof GoldCoin  || entity instanceof MultiplayerRespawn) setupGoldCoin();
		else throw new IllegalArgumentException("AnimationHandler does not support this entity");
		
	}


	public void updateAnimation() {
		Queue<Sprite> sprites = animationStates.get(entity.getState());
		if (timeToUpdate() && sprites.size() > 1)
			sprites = rotateQueue(sprites);
		
		Sprite s = sprites.peek();
		if (entity instanceof MovableEntity && ((MovableEntity)entity).movingRight() == false)
				s = flipSprite(s);
		
		entity.setSprite(s);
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
	
	
	
	private void setupCharacter() {
		Queue<Sprite> run = new LinkedList<>();
		Queue<Sprite> idle = new LinkedList<>();
		Queue<Sprite> ascend = new LinkedList<>();
		Queue<Sprite> descend = new LinkedList<>();
		run.add(new Sprite(new Texture("res/character/characterRun0.png")));
		run.add(new Sprite(new Texture("res/character/characterRun1.png")));
		run.add(new Sprite(new Texture("res/character/characterRun2.png")));
		idle.add(new Sprite(new Texture("res/character/characterIdle0.png")));
		idle.add(new Sprite(new Texture("res/character/characterIdle1.png")));
		idle.add(new Sprite(new Texture("res/character/characterIdle0.png")));
		idle.add(new Sprite(new Texture("res/character/characterIdle2.png")));
		ascend.add(new Sprite(new Texture("res/character/characterJump.png")));
		descend.add(new Sprite(new Texture("res/character/characterFall.png")));
		animationStates.put(STATE.RUN, run);
		animationStates.put(STATE.IDLE, idle);
		animationStates.put(STATE.ASCEND, ascend);
		animationStates.put(STATE.DESCEND, descend);
		entity.setSprite(idle.peek());
	}
	
	
	private void setupGoldCoin() {
		Queue<Sprite> rotate = new LinkedList<>();
		rotate.add(new Sprite(new Texture("res/Coin/Coin0.png")));
		rotate.add(new Sprite(new Texture("res/Coin/Coin1.png")));
		rotate.add(new Sprite(new Texture("res/Coin/Coin2.png")));
		rotate.add(new Sprite(new Texture("res/Coin/Coin3.png")));
		rotate.add(new Sprite(new Texture("res/Coin/Coin4.png")));
		rotate.add(new Sprite(new Texture("res/Coin/Coin5.png")));
		animationStates.put(STATE.STATIC, rotate);
		entity.setSprite(rotate.peek());
	}
}

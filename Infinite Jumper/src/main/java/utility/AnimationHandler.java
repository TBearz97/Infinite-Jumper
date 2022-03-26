package utility;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;

import entities.Entity;
import entities.Entity.STATE;
import entities.GoldCoin;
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
		else if (entity instanceof GoldCoin) setupGoldCoin();
		else throw new IllegalArgumentException("AnimationHandler does not support this entity");
		
	}


	public void updateAnimation() {
		Queue<Sprite> sprites = animationStates.get(entity.getAbsoluteState());
		if (timeToUpdate() && sprites.size() > 1)
			sprites = rotateQueue(sprites);
		
		Sprite s = sprites.peek();
		if (entity.getState() != entity.getAbsoluteState()) 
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
		Queue<Sprite> jump = new LinkedList<>();
		run.add(new Sprite(new Texture("res/character/characterRun0.png")));
		run.add(new Sprite(new Texture("res/character/characterRun1.png")));
		run.add(new Sprite(new Texture("res/character/characterRun2.png")));
		idle.add(new Sprite(new Texture("res/character/characterIdle0.png")));
		idle.add(new Sprite(new Texture("res/character/characterIdle1.png")));
		idle.add(new Sprite(new Texture("res/character/characterIdle0.png")));
		idle.add(new Sprite(new Texture("res/character/characterIdle2.png")));
		jump.add(new Sprite(new Texture("res/character/characterJump.png")));
		animationStates.put(STATE.MOVERIGHT, run);
		animationStates.put(STATE.IDLERIGHT, idle);
		animationStates.put(STATE.JUMPRIGHT, jump);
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

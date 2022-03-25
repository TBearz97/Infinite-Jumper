package entities;

import java.util.HashMap;
import java.util.Queue;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;

import entities.Entity.STATE;


public class AnimationHandler {
	private float timeInterval;
	private float animationElapse = 0.0f;
	private HashMap<STATE, Queue<Sprite>> animationStates;
	private Entity entity;

	public AnimationHandler(Entity entity, HashMap<STATE, Queue<Sprite>> animationStates, float timeInterval) {
		this.entity = entity;
		this.animationStates = animationStates;
		this.timeInterval = timeInterval;
	}


	public void updateAnimation() {
		STATE state = entity.getAbsoluteState();
		
		Queue<Sprite> textures = animationStates.get(state);
		if (timeToUpdate() && textures.size() > 1) {
			textures = rotateQueue(textures);
		}
		Sprite s = textures.peek();
		if (entity.getState() == STATE.MOVELEFT || entity.getState() == STATE.IDLELEFT || entity.getState() == STATE.JUMPLEFT) 
			s = flipSprite(s);
		entity.setImage(s);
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
}

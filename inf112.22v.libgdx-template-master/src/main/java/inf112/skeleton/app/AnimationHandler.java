package inf112.skeleton.app;

import java.util.HashMap;
import java.util.Queue;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;

import inf112.skeleton.app.Entity.STATE;



public class AnimationHandler {
	private float timeInterval;
	private float animationElapse = 0.0f;
	private HashMap<STATE, Queue<Texture>> animationStates;
	private Entity entity;
	
	public AnimationHandler(Entity entity, HashMap<STATE, Queue<Texture>> animationStates, float timeInterval) {
		this.entity = entity;
		this.animationStates = animationStates;
		this.timeInterval = timeInterval;
	}
	
	
	public void updateAnimation() {
		
		Queue<Texture> textures = animationStates.get(entity.getState());
		if (timeToUpdate() && textures.size() > 1) {
			textures = rotateQueue(textures);
		}
		entity.setImage(textures.peek());
	}
	
	
	private boolean timeToUpdate() {
		animationElapse += Gdx.graphics.getDeltaTime();
		if (animationElapse >= timeInterval) {
			animationElapse -= timeInterval;
			return true;
		}
		return false;
	}
	
	
	private Queue<Texture> rotateQueue(Queue<Texture> q) {
		Texture image = q.poll();
		q.add(image);
		return q;
	}
}

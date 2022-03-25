package entities;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import map.GameMap;
import utility.AnimationHandler;

public class PlayableCharacter extends PlayableEntity {
	private HashMap<STATE, Queue<Sprite>> animationStates = new HashMap<>();
	private AnimationHandler animationHandler;
	private boolean passThrough = false;


	public PlayableCharacter(float x, float y, GameMap map, float jumpVelocity, int SPEED, int JUMP, int LEFT, int RIGHT) {
		super(x, y, map, jumpVelocity, SPEED, JUMP, LEFT, RIGHT);
		setUpAnimationHandling();
		animationHandler = new AnimationHandler(this, animationStates, 0.15f);
	}

	@Override
	public void render(SpriteBatch batch) {
			updateAnimation();
			super.render(batch);
	}

	@Override
	protected boolean moveY(float amount) {
		float newY = pos.y + amount;
		if (allowPassThrough(newY)) {
			pos.y = newY;
			grounded = false;
			passThrough = true;
			return true;
		}
		else {
			passThrough = false;
			return super.moveY(amount);
		}
	}

	@Override
	protected boolean moveX(float amount) {
		if (passThrough) {
			pos.x = pos.x + amount;
			return true;
		}
		return super.moveX(amount);
	}

	private boolean allowPassThrough(float newY) {
		if ((newY > pos.y) || (passThrough && map.getCollision().collisionCheck(this, pos.x, newY)))
			return true;
		return false;
	}

	public void updateAnimation() {
		animationHandler.updateAnimation();
	}


	private void setUpAnimationHandling() {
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
		setSprite(idle.peek());
	}
}

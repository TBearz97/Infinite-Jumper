package inf112.skeleton.app;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class PlayableCharacter extends PlayableEntity {
	private HashMap<STATE, Queue<Texture>> animationStates = new HashMap<STATE, Queue<Texture>>();
	private AnimationHandler animationHandler;
	private boolean passThrough = false;
	

	public PlayableCharacter(float x, float y, GameMap map, float jumpVelocity, int SPEED, int JUMP, int LEFT, int RIGHT) {
		super(x, y, map, jumpVelocity, SPEED, JUMP, LEFT, RIGHT);
		setUpAnimationHandling();
		animationHandler = new AnimationHandler(this, animationStates, 0.1f);
		collidable = true;
	}
	
	@Override
	public void render(SpriteBatch batch) {
		applyGravity();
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
		if (newY > pos.y)
			return true;
		if (passThrough && map.doesRectCollideWithMap(pos.x, newY, getWidth(), getHeight()))
			return true;
		return false;
	}
	
	public void updateAnimation() {
		animationHandler.updateAnimation();
	}
	
	
	private void setUpAnimationHandling() {
		Queue<Texture> rightRun = new LinkedList<Texture>();
		Queue<Texture> leftRun = new LinkedList<Texture>();
		Queue<Texture> rightIdle = new LinkedList<Texture>();
		Queue<Texture> leftIdle = new LinkedList<Texture>();
		Queue<Texture> rightJump = new LinkedList<Texture>();
		Queue<Texture> leftJump = new LinkedList<Texture>();
		rightRun.add(new Texture("res/character/characterJump&runRight0.png"));
		rightRun.add(new Texture("res/character/characterRunRight1.png"));
		leftRun.add(new Texture("res/character/characterJump&runLeft0.png"));
		leftRun.add(new Texture("res/character/characterRunLeft1.png"));
		rightIdle.add(new Texture("res/character/characterIdleRight.png"));
		leftIdle.add(new Texture("res/character/characterIdleLeft.png"));
		rightJump.add(new Texture("res/character/characterJump&runRight0.png"));
		leftJump.add(new Texture("res/character/characterJump&runLeft0.png"));
		animationStates.put(STATE.MOVERIGHT, rightRun);
		animationStates.put(STATE.MOVELEFT, leftRun);
		animationStates.put(STATE.IDLERIGHT, rightIdle);
		animationStates.put(STATE.IDLELEFT, leftIdle);
		animationStates.put(STATE.JUMPRIGHT, rightJump);
		animationStates.put(STATE.JUMPLEFT, leftJump);
		setImage(rightIdle.peek());
	}
}

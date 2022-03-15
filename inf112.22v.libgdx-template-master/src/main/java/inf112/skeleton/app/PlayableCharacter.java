package inf112.skeleton.app;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class PlayableCharacter extends PlayableEntity {
	private Queue<Texture> rightRun = new LinkedList<Texture>();
	private Queue<Texture> leftRun = new LinkedList<Texture>();
	private Queue<Texture> idle = new LinkedList<Texture>();
	private Queue<Texture> rightJump = new LinkedList<Texture>();
	private Queue<Texture> leftJump = new LinkedList<Texture>();
	private HashMap<STATE, Queue<Texture>> animationStates = new HashMap<STATE, Queue<Texture>>();
	private AnimationHandler animationHandler;

	public PlayableCharacter(float x, float y, GameMap map, float jumpVelocity, int SPEED, int JUMP, int LEFT, int RIGHT) {
		super(x, y, map, jumpVelocity, SPEED, JUMP, LEFT, RIGHT);
		
		rightRun.add(new Texture("res/character/characterRun0.png"));
		rightRun.add(new Texture("res/character/characterRun1.png"));
		leftRun.add(new Texture("res/character/characterRun2.png"));
		leftRun.add(new Texture("res/character/characterRun3.png"));
		idle.add(new Texture("res/character/characterIdle.png"));
		rightJump.add(new Texture("res/character/characterRun0.png"));
		leftJump.add(new Texture("res/character/characterRun2.png"));
		
		animationStates.put(STATE.RUNRIGHT, rightRun);
		animationStates.put(STATE.RUNLEFT, leftRun);
		animationStates.put(STATE.IDLE, idle);
		animationStates.put(STATE.JUMPRIGHT, rightJump);
		animationStates.put(STATE.JUMPLEFT, leftJump);
		
		animationHandler = new AnimationHandler(this, animationStates, 0.1f);
		image = idle.peek();
	}
	
	@Override
	public void render(SpriteBatch batch) {
		applyGravity();
		updateAnimation();
		super.render(batch);
	}
	
	
	public void updateAnimation() {
		animationHandler.updateAnimation();
	}

}

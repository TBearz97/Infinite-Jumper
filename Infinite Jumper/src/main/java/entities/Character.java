package entities;

import java.util.HashSet;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import map.GameMap;
import utility.AnimationHandler;
import gui.PlatformerGame;

public class Character extends MovableEntity {
	private AnimationHandler animationHandler;
	private PlayerController controller;
	private boolean passThrough = false;
	private HashSet<GoldCoin> collectedCoins = new HashSet<>();
	float timeState=0f;

	public Character(float x, float y, GameMap map, float jumpVelocity, int SPEED, int JUMP, int LEFT, int RIGHT) {
		super(x, y, EntityType.Character, map, jumpVelocity, SPEED);
		controller = new PlayerController(this, JUMP, LEFT, RIGHT);
		setState(STATE.IDLE);
		animationHandler = new AnimationHandler(this, 0.15f);
	}

	
	@Override
	public void render(SpriteBatch batch) {
		updateState();
		controller.receiveControllerInput();
		animationHandler.updateAnimation();
		timeState+=Gdx.graphics.getDeltaTime();
		super.render(batch);
	}
	
	
	protected void interact(Entity e) {
		if (e instanceof Platform) {
			if (getState() != STATE.ASCEND && posY() >= e.posY() + e.getHeight()) 
				passThrough = false;
			else
				passThrough = true;
			}
		
		else if (e instanceof GoldCoin) { //placeholder
			map.removeEntity(e);
			if(timeState>=1f){
				gui.PlatformerGame.addScore(500);
			   timeState=0f; 
			   
			}
			
			}
		
		else if (e instanceof Bug) { //placeholder
			map.restart();
			}
	}

	
	@Override
	protected boolean moveY(float amount) {
		float newY = pos.y + amount;
		collisionAtNewPos(posX(), newY);
		if (passThrough) {
			pos.y = newY;
			grounded = false;
			return true;
		}
		else 
			return super.moveY(amount);
	}

	
	@Override
	protected boolean moveX(float amount) {
		float newX = pos.x + amount;
		if (passThrough) {
			pos.x = newX;
			return true;
		}
		else 
			return super.moveX(amount);
		
	}
	

	private void updateState() {
		if (isGrounded()) {
			if (controller.directionalInput())
				setState(STATE.RUN);
			else
				setState(STATE.IDLE);
		}
		else if (velocityY > 60)
			setState(STATE.ASCEND);
		else
			setState(STATE.DESCEND);
	}
}

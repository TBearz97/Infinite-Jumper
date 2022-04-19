package entities;

import java.util.ArrayList;

import com.badlogic.gdx.Gdx;

import gui.D2game;
import powerups.PowerUp;


public class PlayerController {
	private Player entity;
	private int JUMP, LEFT, RIGHT, DOWN, ACTIVE, DROP;
	private int jumpBufferFrames = 0;
	private int downBufferFrames = 0;
	private boolean active = true;
	private boolean down = false;

	public PlayerController(Player entity, int JUMP, int LEFT, int RIGHT, int DOWN, int ACTIVE, int DROP) {
		this.entity = entity;
		this.JUMP = JUMP;
		this.LEFT = LEFT;
		this.RIGHT = RIGHT;
		this.DOWN = DOWN;
		this.ACTIVE = ACTIVE;
		this.DROP = DROP;
	}

	public void receiveControllerInput() {
		if (active) {
			if (Gdx.input.isKeyPressed(LEFT))
				moveLeft();

			else if (Gdx.input.isKeyPressed(RIGHT))
				moveRight();
			
			if (Gdx.input.isKeyJustPressed(JUMP)){ ;
				jumpBufferFrames = 10;}
			
			else if (Gdx.input.isKeyJustPressed(DOWN)) {
				downBufferFrames = 10;
			}
			
			if (Gdx.input.isKeyJustPressed(ACTIVE)) {
				active();
			}
			if (Gdx.input.isKeyJustPressed(DROP)){
				drop();
			}
			
			if (jumpBufferFrames > 0)
				jump();
			else if (downBufferFrames > 0) {
				down = true;
				fall();
			}
			else down = false;
			
			jumpBufferFrames--;
			downBufferFrames--;
		}
	}
	
	private void drop() {
		if (!entity.getInventory().isEmpty()) {
			Entity x = (Entity) entity.getInventoryQueue().poll();
			entity.getInventory().remove(x.getType());
			entity.map.addEntity(x);
		}
	}

	private void active() {
		ArrayList<PowerUp> removing = new ArrayList<>();
		if (!entity.getInventory().isEmpty()) {
				Entity x = (Entity) entity.getInventoryList().get(0);
				entity.getInventoryList().remove(0).Activate(entity);
				entity.getInventory().remove(x.getType());
				for (PowerUp pu : entity.getInventoryList()) {
					Entity powUp = (Entity) pu;
					if (powUp.getType() == x.getType())
						removing.add(pu);
				}
				entity.getInventoryList().removeAll(removing);
		}
	}

	public boolean directionalInput() {
		return Gdx.input.isKeyPressed(LEFT) || Gdx.input.isKeyPressed(RIGHT);
	}
	
	
	private void moveRight() {
		float amount = Gdx.graphics.getDeltaTime() * entity.getSpeed();
		if (entity.moveX(amount))
			entity.moveRight = true;
	}
	
	private void moveLeft() {
		float amount = 0 - Gdx.graphics.getDeltaTime() * entity.getSpeed();
		if (entity.moveX(amount))
			entity.moveRight = false;
	}
	
	private void jump() {
		if (entity.isGrounded()){
			D2game.jumpSound.play();
			entity.update(Gdx.graphics.getDeltaTime(), entity.getJumpVelocity());
		}
	}
	
	private void fall() {
		if (entity.isGrounded()){
			D2game.jumpSound.play();
			entity.update(Gdx.graphics.getDeltaTime(), -entity.getJumpVelocity()/4);
		}
	}
	
	public void setActive(boolean active) {
		this.active = active;
	}
	
	public boolean allowPassThrough() {
		return down;
	}
}

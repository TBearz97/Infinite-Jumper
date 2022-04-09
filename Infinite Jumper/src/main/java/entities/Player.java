package entities;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import enemy.Enemy;
import map.GameMap;
import powerups.PowerUp;
import utility.AnimationHandler;

public class Player extends MovableEntity {
	private AnimationHandler animationHandler;
	private PlayerController controller;
	public int PlayerID;
	private boolean passThrough = false;

	public Player(float x, float y, GameMap map, float jumpVelocity, int SPEED, int JUMP, int LEFT, int RIGHT, int DOWN, int id) {
		super(x, y, EntityType.Character, map, jumpVelocity, SPEED);
		controller = new PlayerController(this, JUMP, LEFT, RIGHT, DOWN);
		setState(STATE.IDLE);
		animationHandler = new AnimationHandler(this, 0.15f);
		PlayerID = id;
		System.out.println(this.getType().toString());
	}

	
	@Override
	public void render(SpriteBatch batch) {
		updateState();
		controller.receiveControllerInput();
		animationHandler.updateAnimation();
		super.render(batch);
		if (!map.playerStatus.get(this)) {
			setPos(-100, map.cam.position.y);
		}
	}
	
	
	protected void interact(Entity e) {
		if (e instanceof Platform) 
			passThrough = allowPassThrough((Platform) e);
		
		else if (e instanceof PowerUp) { 
				((PowerUp) e).Activate(this);
			}
		
		else if (e instanceof Enemy) {
			((Enemy) e).Attack(this);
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
	
	@Override
	protected boolean canCollide(Entity ent) {
		if (ent instanceof Player) return false;
		return super.canCollide(ent);
	}
	
	
	public void setPos(float x, float y) {
		pos.x = x;
		pos.y = y;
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
	
	private boolean allowPassThrough(Platform p) {
			if (getController().allowPassThrough() || posY() < p.posY() + p.getHeight()) 
				return true;
			else
				return false;
	}
	
	
	public void Die() {
		setWeight(0);
		setPos(-100, 250);
		getController().setActive(false);
		map.playerStatus.replace(this, true, false);
	}
	
	public void Live() {
		setWeight(EntityType.Character.getWeight());
		getController().setActive(true);
		map.playerStatus.replace(this, false, true);
	}
	
	public PlayerController getController() {
		return controller;
	}
}

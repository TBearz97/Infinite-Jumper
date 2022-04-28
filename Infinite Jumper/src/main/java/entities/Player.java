package entities;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import enemy.Enemy;
import gui.D2game;
import map.GameMap;
import powerups.PowerUp;
import utility.AnimationHandler;

public class Player extends MovableEntity {
	private PlayerController controller;
	public int PlayerID;
	private boolean passThrough = false;
	private HashMap<EntityType, Integer> inventory = new HashMap<EntityType, Integer>();
	private ArrayList<PowerUp> inventoryList = new ArrayList<PowerUp>();
	private float timeState = 0f;
	public float rageTime = 0f;
	public float maxRageTime;
	private boolean rage = false;
	
	public AnimationHandler firstInv = new AnimationHandler(EntityType.Character);
	public AnimationHandler secondInv = new AnimationHandler(EntityType.Character);

	public Player(float x, float y, GameMap map, float jumpVelocity, int SPEED, int JUMP, int LEFT, int RIGHT, int DOWN, int ACTIVE, int DROP, int id) {
		super(x, y, EntityType.Character, map, jumpVelocity, SPEED);
		controller = new PlayerController(this, JUMP, LEFT, RIGHT, DOWN, ACTIVE);
		setState(STATE.IDLE);
		PlayerID = id;
	}

	
	@Override
	public void render(SpriteBatch batch) {
		updateState();
		controller.receiveControllerInput();
		super.render(batch);
		if (!map.playerStatus.get(this)) {
			setPos(-100, map.cam.position.y);
		}
		if (Rage()) {
			rageTime+=Gdx.graphics.getDeltaTime();
		}
	}
	
	@Override
	protected void interact(List<Entity> list) {
		passThrough = true;
		for (Entity e : list) {
			if (e instanceof Platform && passThrough) {
				passThrough = allowPassThrough((Platform) e);
			}
			else if (e instanceof PowerUp) {
				if(timeState >=1f){
					map.removeEntity(e);
					D2game.coinSound.play();
					
					inventoryList.add((PowerUp) e);
					int amount = 0;
					if (inventory.containsKey(e.getType())) {
						amount = inventory.get(e.getType()) + 1;
						inventory.replace(e.getType(), amount);
					} else
						inventory.put(e.getType(), 1);
					timeState=0f; 
				}
				timeState += 0.1f;
		}
		
		else if (e instanceof Enemy) {
			if (Rage())
				((Enemy) e).Die();
			else
				((Enemy) e).Attack(this);
			}
			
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
		collisionAtNewPos(newX, posY());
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
	
	/**
	 * Updates the player's state variable, which is primarily used for animation handling
	 */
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
	
	/**
	 * Checks whether the player should be allowed to ignore collision with the given platform
	 */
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

	
	public boolean Rage () {
		if (rageTime < maxRageTime) {
			return true;
		} else {
			setRage(false);
			return false;
		}
	}
	
	public void Live() {
		setWeight(EntityType.Character.getWeight());
		getController().setActive(true);
		map.playerStatus.replace(this, false, true);
	}
	
	public PlayerController getController() {
		return controller;
	}
	
	public HashMap<EntityType, Integer> getInventory(){
		return inventory;
	}
	
	public ArrayList<PowerUp> getInventoryList(){
		return inventoryList;
	}

	
	public boolean getRage () {
		return rage;
	}
	
	private void rageAnimationChange() {
		animHandler.rageChange(this);
	}
	
	public void setRage(boolean rage) {
		if (getRage() != rage) {
			this.rage = rage;
			rageAnimationChange();
		}
	}
}

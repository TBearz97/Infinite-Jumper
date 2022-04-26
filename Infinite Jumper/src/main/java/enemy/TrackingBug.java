package enemy;


import com.badlogic.gdx.Gdx;
import entities.Entity;
import entities.EntityType;
import entities.Player;
import map.GameMap;

public class TrackingBug extends Bug {
	
	private int spawnRate = 10;
	private Player target;
	
	public TrackingBug(float x, float y, GameMap map, int SPEED) {
		super(x, y, EntityType.TrackingBug, map, SPEED);
		target = map.getAPlayer();
	}

	
	@Override
	protected void timeStep() {
		checkIfTargetDead();
		if (movingRight() == true)  {
			float amount = Gdx.graphics.getDeltaTime() * getSpeed();
		     if (!moveX(amount) || (this.posX() > target.posX() + 50 && isGrounded())) {
		           moveRight = false;
		      }
		}
		else if (movingRight() == false) {
			float amount = 0 - Gdx.graphics.getDeltaTime() * getSpeed();
		     if (!moveX(amount) || (this.posX() < target.posX() - 50 && isGrounded())) {
		           moveRight = true;
		     }
		}
	}
	
	private void checkIfTargetDead() {
		if (gui.GUI.MultiPlayer && !map.playerStatus.get(target)) {
			target = map.getOtherPlayer(target.PlayerID);
		}
	}
	
	@Override
	public Entity create(float x, float y) {
		return new TrackingBug(x - this.getWidth()/2, y, map, getSpeed());
	}

	@Override
	public void setSpawnRate(int rate) {
		this.spawnRate = rate;
	}

	@Override
	public int getSpawnRate() {
		return spawnRate;
	}
}

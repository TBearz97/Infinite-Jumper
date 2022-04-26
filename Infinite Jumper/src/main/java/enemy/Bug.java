package enemy;

import java.util.List;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import entities.Entity;
import entities.EntityType;
import entities.MovableEntity;
import entities.Player;
import map.GameMap;
import utility.Spawnable;

public class Bug extends MovableEntity implements Enemy, Spawnable{
	private int bugSpeed;
	private int spawnRate = 10;
	private Player target;

	public Bug(float x, float y, GameMap map, int SPEED) {
		super(x, y, EntityType.Bug, map, 0, SPEED);
		bugSpeed = SPEED;
		setState(STATE.RUN);
		target = map.getAPlayer();
	}

	@Override
	public void render(SpriteBatch batch) {
		checkIfTargetDead();
		timeStep();
		super.render(batch);
		if (animHandler.dead)
			map.removeEntity(this);
	}		
	
	private void checkIfTargetDead() {
		if (gui.GUI.MultiPlayer && !map.playerStatus.get(target)) {
			target = map.getOtherPlayer(target.PlayerID);
		}
	}

	@Override
	protected void interact(List<Entity> list) {
		for (Entity e : list) {
			if (e instanceof Player) {
				if (((Player) e).getRage()) {
					Die();
				} else {
					Attack((Player) e);
				}
			}
		}
	}

	private void timeStep() {

		// Move left until colliding with something, then move right until collision (infinite loop)
		if (movingRight() == true)  {
			float amount = Gdx.graphics.getDeltaTime() * getSpeed();
		     if (target != null && (!moveX(amount) || (this.posX() > target.posX() + 50 && this.grounded))) {
		           moveRight = false;
		      }
		}
		else if (movingRight() == false) {
			float amount = 0 - Gdx.graphics.getDeltaTime() * getSpeed();
		     if (target != null && (!moveX(amount) || (this.posX() - 20 < target.posX() - 50 && this.grounded))) {
		           moveRight = true;
		     }
		}

		
	}


	@Override
	public void setSpawnRate(int rate) {
		spawnRate = rate;
	}

	@Override
	public int getSpawnRate() {
		return spawnRate;
	}

	@Override
	public Entity create(float x, float y) {
		return new Bug(x - this.getWidth()/2, y, map, bugSpeed);
	}

	@Override
	public void Attack(Player e) {
		e.Die();
	}

	@Override
	public void Die() {
		setState(STATE.DIE);
	}
}

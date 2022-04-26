package enemy;

import java.util.List;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import entities.EntityType;
import entities.MovableEntity;
import entities.Player;
import entities.Entity;
import map.GameMap;
import utility.Spawnable;

public abstract class Bug extends MovableEntity implements Enemy, Spawnable {
	private int spawnRate = 10;

	public Bug(float x, float y, EntityType type, GameMap map, int SPEED) {
		super(x, y, type, map, 0, SPEED);
		setState(STATE.RUN);
	}
	
	@Override
	public void render(SpriteBatch batch) {
		super.render(batch);
		timeStep();
		if (animHandler.dead)
			map.removeEntity(this);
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
	
	
	/**
	 * The bug's movement logic. Runs every frame. 
	 */
	protected abstract void timeStep();
	
	@Override
	public void setSpawnRate(int rate) {
		spawnRate = rate;
	}

	@Override
	public int getSpawnRate() {
		return spawnRate;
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

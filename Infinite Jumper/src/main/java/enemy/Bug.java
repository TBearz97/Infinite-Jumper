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
	
	public Bug(float x, float y, EntityType type, GameMap map, int SPEED) {
		super(x, y, type, map, 0, SPEED);
		setState(STATE.RUN);
	}
	
	
	@Override
	public void render(SpriteBatch batch) {
		timeStep();
		super.render(batch);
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
	 * Main logic-loop for bug. Runs every frame and decides bug movement and interaction
	 */
	protected abstract void timeStep();
	
	
	@Override
	public void Attack(Player e) {
		e.Die();
	}

	@Override
	public void Die() {
		setState(STATE.DIE);
	}
	
}

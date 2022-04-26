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
	private Player target;

	public Bug(float x, float y, EntityType type, GameMap map, int SPEED) {
		super(x, y, type, map, 0, SPEED);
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

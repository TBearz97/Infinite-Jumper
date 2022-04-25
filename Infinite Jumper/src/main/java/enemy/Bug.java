package enemy;

import java.util.List;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import entities.Entity;
import entities.EntityType;
import entities.MovableEntity;
import entities.Player;
import map.GameMap;
import utility.AnimationHandler;
import utility.Spawnable;

public class Bug extends MovableEntity implements Enemy, Spawnable{
	private int bugSpeed;
	private int spawnRate = 10;

	public Bug(float x, float y, GameMap map, int SPEED) {
		super(x, y, EntityType.Bug, map, 0, SPEED);
		bugSpeed = SPEED;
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
	
//	protected void interact(Entity e) {
//		if (e instanceof Player) {
//			Attack((Player) e);
//		}
//	}

	private void timeStep() {

		// Move left until colliding with something, then move right until collision (infinite loop)
		if (movingRight() == true)  {
			float amount = Gdx.graphics.getDeltaTime() * getSpeed();
		     if (!moveX(amount) || (this.posX() > map.getAPlayer().posX() + 50 && this.grounded)) {
		           moveRight = false;
		      }
		}
		else if (movingRight() == false) {
			float amount = 0 - Gdx.graphics.getDeltaTime() * getSpeed();
		     if (!moveX(amount) || (this.posX() - 20 < map.getAPlayer().posX() - 50 && this.grounded)) {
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

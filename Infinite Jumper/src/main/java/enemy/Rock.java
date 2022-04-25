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



public class Rock extends MovableEntity implements Enemy,Spawnable{
	private int RockSpeed;
	private int spawnRate = 15;


	public Rock(float x, float y, GameMap map, int SPEED) {
		super(x, y, EntityType.Rock, map, 0, SPEED);
		RockSpeed= SPEED;
		setState(STATE.DESCEND);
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

	private void timeStep() {


		
	}
	@Override

	protected boolean moveY(float amount) {
		float newY = pos.y + amount;
		if(collisionAtNewPos(posX(), newY)) {
		}
		pos.y = newY;
		grounded = false;
		return true;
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
		return new Rock(x - this.getWidth()/2, y, map, RockSpeed);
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
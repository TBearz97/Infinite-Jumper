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


public class Flying extends MovableEntity implements Enemy,Spawnable{
	private int flyspeed;
	private int spawnRate = 10;


	public Flying(float x, float y, GameMap map, int SPEED) {
		super(x, y, EntityType.Flying, map, 0, SPEED);
		flyspeed = SPEED;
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
	public void update(float deltaTime, float gravity) {
		float amount = velocityY ;
		moveY(amount);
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
	//	if (e instanceof Player) {
		//	Attack((Player) e);
		//}
	//}

	private void timeStep() {

	//	 Move left until colliding with something, then move right until collision (infinite loop)
		if (movingRight() == true)  {
			float amount = Gdx.graphics.getDeltaTime() * getSpeed();
		     if (this.posX() > 500 - this.getWidth() || !moveX(amount)) {
		           moveRight = false;
		      }
		}
		else if (movingRight() == false) {
			float amount = 0 - Gdx.graphics.getDeltaTime()*  getSpeed();
		     if (this.posX() < 0 || !moveX(amount)) {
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
		return new Flying(x - this.getWidth()/2, y, map, flyspeed);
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
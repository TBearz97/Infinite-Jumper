package enemy;


import com.badlogic.gdx.Gdx;
import entities.Entity;
import entities.EntityType;
import map.GameMap;


public class FlyingBug extends Bug {
	private int spawnRate = 10;
	
	public FlyingBug(float x, float y, GameMap map, int SPEED) {
		super(x, y, EntityType.FlyingBug, map, SPEED);
		setWeight(0);
	}

	@Override
	protected void timeStep() {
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
	public Entity create(float x, float y) {
		return new FlyingBug(x - this.getWidth()/2, y, map, getSpeed());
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
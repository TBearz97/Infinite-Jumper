package enemy;


import com.badlogic.gdx.Gdx;
import entities.Entity;
import entities.EntityType;
import map.GameMap;

public class TrackingBug extends Bug {
	public TrackingBug(float x, float y, GameMap map, int SPEED) {
		super(x, y, EntityType.TrackingBug, map, SPEED);
	}

	
	@Override
	protected void timeStep() {
		// Move left until colliding with something, then move right until collision (infinite loop)
		if (movingRight() == true)  {
			float amount = Gdx.graphics.getDeltaTime() * getSpeed();
		     if (!moveX(amount) || (this.posX() > map.getAPlayer().posX() + 50 && isGrounded())) {
		           moveRight = false;
		      }
		}
		else if (movingRight() == false) {
			float amount = 0 - Gdx.graphics.getDeltaTime() * getSpeed();
		     if (!moveX(amount) || (this.posX() - 20 < map.getAPlayer().posX() - 50 && isGrounded())) {
		           moveRight = true;
		     }
		}
	}
	
	@Override
	public Entity create(float x, float y) {
		return new TrackingBug(x - this.getWidth()/2, y, map, getSpeed());
	}
}

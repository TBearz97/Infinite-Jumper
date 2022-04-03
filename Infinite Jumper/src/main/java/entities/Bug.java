package entities;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import map.GameMap;

public class Bug extends MovableEntity{

	public Bug(float x, float y, GameMap map, int SPEED) {
		super(x, y, EntityType.BUG, map, 0, SPEED);
		setSprite(new Sprite(new Texture("res/Bug/Bug.png")));
		setState(STATE.RUN);
	}

	@Override
	public void render(SpriteBatch batch) {
		timeStep();
		super.render(batch);
	}		
	
	protected void interact(Entity e) {
		if (e instanceof Character) {
			map.restart();
		}
	}

	private void timeStep() {

		// Move left until colliding with something, then move right until collision (infinite loop)
		if (movingRight() == true)  {
			float amount = Gdx.graphics.getDeltaTime() * getSpeed();
		     if (!moveX(amount)) {
		           moveRight = false;
		      }
		}
		else if (movingRight() == false) {
			float amount = 0 - Gdx.graphics.getDeltaTime() * getSpeed();
		     if (!moveX(amount)) {
		           moveRight = true;
		     }
		}

		
	}

}

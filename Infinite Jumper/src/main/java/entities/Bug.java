package entities;

import com.badlogic.gdx.graphics.Texture;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import map.GameMap;
import com.badlogic.gdx.Gdx;

public class Bug extends MovableEntity{

	public Bug(float x, float y, GameMap map, int SPEED) {
		super(x, y, EntityType.BUG, map, SPEED);
		setImage(new Texture("res/greenslime_down_2.png"));
		setState(STATE.MOVERIGHT);
	}

	@Override
	public void render(SpriteBatch batch) {
		timeStep();
		super.render(batch);	
	}
	
	private void timeStep() {
		// Move left until colliding with something, then move right until collision (infinite loop)

		float amount;
		if (state == STATE.MOVERIGHT)  {
			amount = 0 - Gdx.graphics.getDeltaTime() * SPEED;
		     if (!moveX(amount)) {
		           setState(STATE.MOVELEFT);
		      }
		}
		else if (state == STATE.MOVELEFT) {
			amount = 0 + Gdx.graphics.getDeltaTime() * SPEED;
		     if (!moveX(amount)) {
		           setState(STATE.MOVERIGHT);
		     }
		}
	}

}

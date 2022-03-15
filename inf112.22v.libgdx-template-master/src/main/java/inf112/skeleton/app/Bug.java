package inf112.skeleton.app;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.Gdx;

public class Bug extends Entity{
	
	private static final int SPEED = 40;
	private int state = 0;

	public Bug(float x, float y, GameMap map) {
		super(x, y, EntityType.BUG, map);
		image = new Texture("res/greenslime_down_2.png");
	}

	@Override
	public void render(SpriteBatch batch) {
		// Move left until colliding with something, then move right until collision (infinite loop)
		
		float amount;
		if (state == 0)  {
			amount = 0 - Gdx.graphics.getDeltaTime() * SPEED;
		     if (!moveX(amount)) {
		           state = 1;
		      }
		}
		else if (state == 1) {
			amount = 0 + Gdx.graphics.getDeltaTime() * SPEED;
		     if (!moveX(amount)) {
		           state = 0;
		      }
		}
		batch.draw(image, (int) pos.x, (int) pos.y, getWidth(), getHeight());	
	}

	@Override
	public void updateAnimation() {
		// TODO Auto-generated method stub
		
	}

}

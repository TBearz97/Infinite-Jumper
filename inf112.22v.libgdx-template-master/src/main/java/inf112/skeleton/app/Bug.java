package inf112.skeleton.app;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Bug extends Entity{
	
	private static final int SPEED =80;
	Texture image;

	public Bug(float x, float y, GameMap map) {
		super(x, y, EntityType.BUG, map);
		image = new Texture("greenslime_down_2.png");
		// TODO Auto-generated constructor stub
	}
	@Override
	public void update(float deltaTime, float gravity) {
		
		super.update(deltaTime, gravity);
	}

	@Override
	public void render(SpriteBatch batch) {
		batch.draw(image, pos.x, pos.y, getWidth(),getHeight());
		// TODO Auto-generated method stub
		
	}

}

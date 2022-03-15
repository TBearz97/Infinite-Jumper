package inf112.skeleton.app;


import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

/*
    Gold Coin
 */

public class GoldCoin extends Entity{

    public GoldCoin(float x, float y, GameMap map) {
        super(x, y, EntityType.Coin, map);
        image = new Texture("res/Plain-Game-Gold-Coin-PNG-File.png");
    }

    @Override
    public void render(SpriteBatch batch) {
        float amount;
        batch.draw(image, (int) pos.x, (int) pos.y, getWidth(), getHeight());
    }

	@Override
	public void updateAnimation() {
		// TODO Auto-generated method stub
		
	}

}

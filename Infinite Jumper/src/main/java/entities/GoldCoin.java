package entities;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import map.GameMap;
import utility.AnimationHandler;

/*
    Gold Coin
 */

public class GoldCoin extends Entity {
	private AnimationHandler animationHandler;

    public GoldCoin(float x, float y, GameMap map) {
        super(x, y, EntityType.Coin, map);
        collidable = false;
		animationHandler = new AnimationHandler(this, 0.1f);
    }
    
    @Override
	public void render(SpriteBatch batch) {
    	animationHandler.updateAnimation();
    	super.render(batch);
    }
    
}

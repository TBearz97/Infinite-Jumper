package powerups;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import entities.Entity;
import entities.EntityType;
import entities.Player;
import map.GameMap;
import utility.AnimationHandler;

/*
    Gold Coin
 */

public class GoldCoin extends Entity implements PowerUp{
	private AnimationHandler animationHandler;
	float timeState=0f;

    public GoldCoin(float x, float y, GameMap map) {
        super(x, y, EntityType.Coin, map);
        collidable = false;
		animationHandler = new AnimationHandler(this, 0.1f);
    }
    
    @Override
	public void render(SpriteBatch batch) {
    	animationHandler.updateAnimation();
    	super.render(batch);
    	timeState+=Gdx.graphics.getDeltaTime();
    }

	@Override
	public void Activate(Player character) {
		if (character.getInventory().containsKey(this.getType())) {
			gui.PlatformerGame.addScore(10 * character.getInventory().get(this.getType()));
		}
	}

	@Override
	public void setSpawnRate(int rate) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public int getSpawnRate() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public PowerUp create(float x, float y) {
		return new GoldCoin(x - this.getWidth()/2, y, map);
	}
}

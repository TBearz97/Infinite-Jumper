package powerups;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import entities.Entity;
import entities.EntityType;
import entities.Player;
import map.GameMap;
import utility.AnimationHandler;
import utility.Spawnable;

/*
    Gold Coin
 */

public class GoldCoin extends Entity implements PowerUp, Spawnable{
	float timeState=0f;
	private int spawnRate = 40;

    public GoldCoin(float x, float y, GameMap map) {
        super(x, y, EntityType.Coin, map);
        collidable = false;
    }
    
    @Override
	public void render(SpriteBatch batch) {
    	super.render(batch);
    	timeState+=Gdx.graphics.getDeltaTime();
    }

	@Override
	public void Activate(Player character) {
		if (character.getInventory().containsKey(this.getType())) {
			gui.HUD.addScore(10 * character.getInventory().get(this.getType()));
		}
	}

	@Override
	public void setSpawnRate(int rate) {
		this.spawnRate  = rate;
	}

	@Override
	public int getSpawnRate() {
		return spawnRate;
	}

	@Override
	public Entity create(float x, float y) {
		return new GoldCoin(x - this.getWidth()/2, y, map);
	}
}

package powerups;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import entities.Entity;
import entities.EntityType;
import entities.Player;
import map.GameMap;
import utility.AnimationHandler;

public class Rage extends Entity implements PowerUp{
	private AnimationHandler animationHandler;
	
	public Rage(float x, float y, GameMap map) {
		super(x, y, EntityType.Rage, map);
		collidable = false;
		animationHandler = new AnimationHandler(this, 0.1f);
	}

	@Override
	public void Activate(Player character) {
		if (character.getRage()) {
			character.maxRageTime = character.maxRageTime + 5 * character.getInventory().get(this.getType());
		} else {
			character.rageTime = 0f;
			character.setRage(true);
			character.maxRageTime = 5 * character.getInventory().get(this.getType());
		}
	}

	@Override
	public void render(SpriteBatch batch) {
    	animationHandler.updateAnimation();
    	super.render(batch);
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
		return new Rage(x - this.getWidth()/2, y, map);
	}

}

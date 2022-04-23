package powerups;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import entities.Entity;
import entities.EntityType;
import entities.Player;
import map.GameMap;
import utility.AnimationHandler;
import utility.Spawnable;

public class Rage extends Entity implements PowerUp, Spawnable{
	
	private int spawnRate = 15;

	public Rage(float x, float y, GameMap map) {
		super(x, y, EntityType.Rage, map);
		collidable = false;
	}
	
	@Override
	public void render(SpriteBatch batch) {
		super.render(batch);
	}
	
	@Override
	protected void draw(SpriteBatch batch) {
		batch.draw(sprite, posX(), posY(), getWidth(), getHeight());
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
	public void setSpawnRate(int rate) {
		this.spawnRate  = rate;
	}

	@Override
	public int getSpawnRate() {
		return spawnRate;
	}

	@Override
	public Entity create(float x, float y) {
		return new Rage(x - this.getWidth()/2, y, map);
	}

}

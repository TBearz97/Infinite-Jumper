package powerups;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import entities.Entity;
import entities.EntityType;
import entities.Platform;
import entities.Player;
import map.GameMap;
import utility.AnimationHandler;
import utility.Spawnable;

public class SpawnPlatform extends Entity implements PowerUp, Spawnable{

	private int spawnRate = 15;
	
	public SpawnPlatform(float x, float y, GameMap map) {
		super(x, y, EntityType.SpawnPlatform, map);
		collidable = false;
	}

	@Override
	public void Activate(Player character) {
		int size = character.getInventory().get(this.getType());
		if (size < 2)
			size = 2;
		int posX = (int) character.posX() - (size * 16)/2 + character.getWidth()/2;
		int posY = (int) character.posY();
		
		map.addEntity(new Platform(posX, posY - 20, map, size));
	}

	@Override
	public void setSpawnRate(int rate) {
		this.spawnRate = rate;
	}

	@Override
	public int getSpawnRate() {
		return spawnRate;
	}

	@Override
	public Entity create(float x, float y) {
		return new SpawnPlatform(x - this.getWidth()/2, y, map);
	}

}

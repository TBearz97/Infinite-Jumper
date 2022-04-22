package powerups;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import entities.Entity;
import entities.EntityType;
import entities.Platform;
import entities.Player;
import map.GameMap;
import utility.AnimationHandler;

public class SpawnPlatform extends Entity implements PowerUp{
	private AnimationHandler animationHandler;

	public SpawnPlatform(float x, float y, GameMap map) {
		super(x, y, EntityType.SpawnPlatform, map);
		collidable = false;
		animationHandler = new AnimationHandler(this, 0.1f);
	}
	
	 @Override
		public void render(SpriteBatch batch) {
	    	animationHandler.updateAnimation();
			batch.draw(sprite, posX(), posY(), 20, 20);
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
		// TODO Auto-generated method stub
		
	}

	@Override
	public int getSpawnRate() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public PowerUp create(float x, float y) {
		return new SpawnPlatform(x - this.getWidth()/2, y, map);
	}

}
